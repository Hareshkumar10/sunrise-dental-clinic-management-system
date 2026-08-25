package sunrise.dental.clinic.dao;

import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.ClinicalRecord;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Persists clinical records while protecting completed notes from overwrite. */
public final class ClinicalRecordDao {

    public record ClinicalAppointment(
            long appointmentId,
            long patientId,
            long dentistId,
            String appointmentNumber,
            String patientNumber,
            String patientName,
            LocalDateTime scheduledStart,
            String treatmentName) {
        @Override
        public String toString() {
            return appointmentNumber + " — " + patientName + " — " + scheduledStart.toLocalDate();
        }
    }

    public List<ClinicalAppointment> findClinicalAppointments() throws SQLException {
        String sql =
                """
                SELECT a.appointment_id, a.patient_id, a.dentist_id, a.appointment_number,
                       p.patient_number, CONCAT(p.first_name, ' ', p.last_name) patient_name,
                       a.scheduled_start, COALESCE(t.treatment_name, 'General appointment') treatment_name
                FROM appointments a
                JOIN patients p ON p.patient_id = a.patient_id
                LEFT JOIN treatments t ON t.treatment_id = a.primary_treatment_id
                WHERE a.status NOT IN ('CANCELLED', 'NO_SHOW')
                ORDER BY a.scheduled_start DESC
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {
            List<ClinicalAppointment> appointments = new ArrayList<>();
            while (result.next()) {
                appointments.add(
                        new ClinicalAppointment(
                                result.getLong("appointment_id"),
                                result.getLong("patient_id"),
                                result.getLong("dentist_id"),
                                result.getString("appointment_number"),
                                result.getString("patient_number"),
                                result.getString("patient_name"),
                                result.getTimestamp("scheduled_start").toLocalDateTime(),
                                result.getString("treatment_name")));
            }
            return appointments;
        }
    }

    public Optional<ClinicalRecord> findByAppointment(long appointmentId) throws SQLException {
        String sql = "SELECT * FROM clinical_records WHERE appointment_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, appointmentId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(map(result)) : Optional.empty();
            }
        }
    }

    public ClinicalRecord saveDraft(ClinicalRecord record) throws SQLException {
        Optional<ClinicalRecord> existing = findByAppointment(record.appointmentId());
        if (existing.isEmpty()) return insertDraft(record);
        if (!"DRAFT".equals(existing.get().status())) {
            throw new SQLException("Completed clinical records cannot be overwritten.");
        }
        String sql =
                """
                UPDATE clinical_records SET findings=?, treatment_notes=?, prescription=?,
                    follow_up_date=?, follow_up_advice=?
                WHERE clinical_record_id=? AND record_status='DRAFT'
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            setNotes(statement, record);
            statement.setLong(6, existing.get().id());
            if (statement.executeUpdate() != 1)
                throw new SQLException("Clinical draft was not updated.");
        }
        return findByAppointment(record.appointmentId()).orElseThrow();
    }

    private ClinicalRecord insertDraft(ClinicalRecord record) throws SQLException {
        String sql =
                """
                INSERT INTO clinical_records
                    (appointment_id,patient_id,dentist_id,findings,treatment_notes,prescription,
                     follow_up_date,follow_up_advice,record_status,created_by)
                VALUES (?,?,?,?,?,?,?,?,'DRAFT',?)
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, record.appointmentId());
            statement.setLong(2, record.patientId());
            statement.setLong(3, record.dentistId());
            setNotes(statement, record, 4);
            statement.setLong(9, record.createdBy());
            statement.executeUpdate();
        }
        return findByAppointment(record.appointmentId()).orElseThrow();
    }

    public void complete(long clinicalRecordId) throws SQLException {
        String sql =
                """
                UPDATE clinical_records SET record_status='COMPLETED', completed_at=NOW()
                WHERE clinical_record_id=? AND record_status='DRAFT'
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, clinicalRecordId);
            if (statement.executeUpdate() != 1)
                throw new SQLException("Only a draft record can be completed.");
        }
    }

    public void addAmendment(long recordId, String text, String reason, long userId)
            throws SQLException {
        String insertSql =
                """
                INSERT INTO clinical_record_amendments
                    (clinical_record_id,amendment_text,amendment_reason,amended_by)
                SELECT clinical_record_id,?,?,? FROM clinical_records
                WHERE clinical_record_id=? AND record_status IN ('COMPLETED','AMENDED')
                """;
        String updateSql =
                "UPDATE clinical_records SET record_status='AMENDED' WHERE clinical_record_id=?";
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement insert = connection.prepareStatement(insertSql);
                    PreparedStatement update = connection.prepareStatement(updateSql)) {
                insert.setString(1, text);
                insert.setString(2, reason);
                insert.setLong(3, userId);
                insert.setLong(4, recordId);
                if (insert.executeUpdate() != 1) {
                    throw new SQLException(
                            "Complete the clinical record before adding an amendment.");
                }
                update.setLong(1, recordId);
                update.executeUpdate();
                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    private void setNotes(PreparedStatement statement, ClinicalRecord record) throws SQLException {
        setNotes(statement, record, 1);
    }

    private void setNotes(PreparedStatement statement, ClinicalRecord record, int start)
            throws SQLException {
        statement.setString(start, record.findings());
        statement.setString(start + 1, record.treatmentNotes());
        statement.setString(start + 2, blankToNull(record.prescription()));
        if (record.followUpDate() == null) statement.setNull(start + 3, Types.DATE);
        else statement.setDate(start + 3, Date.valueOf(record.followUpDate()));
        statement.setString(start + 4, blankToNull(record.followUpAdvice()));
    }

    private ClinicalRecord map(ResultSet result) throws SQLException {
        Date followUp = result.getDate("follow_up_date");
        Timestamp completed = result.getTimestamp("completed_at");
        return new ClinicalRecord(
                result.getLong("clinical_record_id"),
                result.getLong("appointment_id"),
                result.getLong("patient_id"),
                result.getLong("dentist_id"),
                result.getString("findings"),
                result.getString("treatment_notes"),
                result.getString("prescription"),
                followUp == null ? null : followUp.toLocalDate(),
                result.getString("follow_up_advice"),
                result.getString("record_status"),
                result.getLong("created_by"),
                completed == null ? null : completed.toLocalDateTime());
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
