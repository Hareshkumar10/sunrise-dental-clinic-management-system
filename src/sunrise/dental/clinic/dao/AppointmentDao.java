package sunrise.dental.clinic.dao;

import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.Appointment;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Provides appointment scheduling and status database operations. */
public final class AppointmentDao {

    public static class DentistOption {
        private final long id;
        private final String name;

        public DentistOption(long id, String name) {
            this.id = id;
            this.name = name;
        }

        public long id() { return id; }
        public String name() { return name; }

        @Override
        public String toString() {
            return name;
        }
    }

    public static class TreatmentOption {
        private final long id;
        private final String name;
        private final int estimatedMinutes;

        public TreatmentOption(long id, String name, int estimatedMinutes) {
            this.id = id;
            this.name = name;
            this.estimatedMinutes = estimatedMinutes;
        }

        public long id() { return id; }
        public String name() { return name; }
        public int estimatedMinutes() { return estimatedMinutes; }

        @Override
        public String toString() {
            return name;
        }
    }

    private static final String SELECT_APPOINTMENT =
            """
            SELECT a.appointment_id, a.appointment_number, a.patient_id,
                   p.patient_number, CONCAT(p.first_name, ' ', p.last_name) AS patient_name,
                   a.dentist_id, d.full_name AS dentist_name, a.primary_treatment_id,
                   COALESCE(t.treatment_name, 'General appointment') AS treatment_name,
                   a.scheduled_start, a.scheduled_end, a.status, a.reason
            FROM appointments a
            JOIN patients p ON p.patient_id = a.patient_id
            JOIN dentists d ON d.dentist_id = a.dentist_id
            LEFT JOIN treatments t ON t.treatment_id = a.primary_treatment_id
            """;

    public List<Appointment> findBySchedule(LocalDate date, long dentistId, String status)
            throws SQLException {
        String sql =
                SELECT_APPOINTMENT
                        + """
                        WHERE DATE(a.scheduled_start) = ?
                          AND (? = 0 OR a.dentist_id = ?)
                          AND (? = '' OR a.status = ?)
                        ORDER BY a.scheduled_start
                        """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, Date.valueOf(date));
            statement.setLong(2, dentistId);
            statement.setLong(3, dentistId);
            String cleanStatus = status == null ? "" : status;
            statement.setString(4, cleanStatus);
            statement.setString(5, cleanStatus);
            try (ResultSet result = statement.executeQuery()) {
                List<Appointment> appointments = new ArrayList<>();
                while (result.next()) appointments.add(map(result));
                return appointments;
            }
        }
    }

    public Optional<Appointment> findById(long appointmentId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(
                                SELECT_APPOINTMENT + " WHERE a.appointment_id = ?")) {
            statement.setLong(1, appointmentId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(map(result)) : Optional.empty();
            }
        }
    }

    public Optional<Appointment> findByNumber(String appointmentNumber) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(
                                SELECT_APPOINTMENT + " WHERE a.appointment_number = ?")) {
            statement.setString(1, appointmentNumber);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(map(result)) : Optional.empty();
            }
        }
    }

    public List<Appointment> findByPatientId(long patientId) throws SQLException {
        String sql = SELECT_APPOINTMENT + " WHERE a.patient_id = ? ORDER BY a.scheduled_start DESC";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, patientId);
            try (ResultSet result = statement.executeQuery()) {
                List<Appointment> appointments = new ArrayList<>();
                while (result.next()) {
                    appointments.add(map(result));
                }
                return appointments;
            }
        }
    }

    public List<DentistOption> findActiveDentists() throws SQLException {
        String sql =
                "SELECT dentist_id, full_name FROM dentists WHERE active = TRUE ORDER BY full_name";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {
            List<DentistOption> dentists = new ArrayList<>();
            while (result.next())
                dentists.add(new DentistOption(result.getLong(1), result.getString(2)));
            return dentists;
        }
    }

    public long findDentistIdByUser(long userId) throws SQLException {
        String sql = "SELECT dentist_id FROM dentists WHERE user_id=? AND active=TRUE";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, userId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? result.getLong(1) : -1;
            }
        }
    }

    public List<TreatmentOption> findActiveTreatments() throws SQLException {
        String sql =
                """
                SELECT treatment_id, treatment_name, estimated_minutes
                FROM treatments WHERE active = TRUE ORDER BY treatment_name
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {
            List<TreatmentOption> treatments = new ArrayList<>();
            while (result.next()) {
                treatments.add(
                        new TreatmentOption(
                                result.getLong(1), result.getString(2), result.getInt(3)));
            }
            return treatments;
        }
    }

    public boolean isDentistAvailable(
            long dentistId, LocalDateTime start, LocalDateTime end, long excludedAppointmentId)
            throws SQLException {
        String sql =
                """
                SELECT COUNT(*)
                FROM appointments
                WHERE dentist_id = ? AND appointment_id <> ?
                  AND status NOT IN ('CANCELLED', 'NO_SHOW')
                  AND scheduled_start < ? AND scheduled_end > ?
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, dentistId);
            statement.setLong(2, excludedAppointmentId);
            statement.setTimestamp(3, Timestamp.valueOf(end));
            statement.setTimestamp(4, Timestamp.valueOf(start));
            try (ResultSet result = statement.executeQuery()) {
                result.next();
                return result.getInt(1) == 0;
            }
        }
    }

    public Appointment insert(Appointment appointment, long createdBy) throws SQLException {
        String sql =
                """
                INSERT INTO appointments
                    (appointment_number, patient_id, dentist_id, primary_treatment_id,
                     scheduled_start, scheduled_end, status, reason, created_by)
                VALUES (?, ?, ?, ?, ?, ?, 'SCHEDULED', ?, ?)
                """;
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                long id;
                try (PreparedStatement statement =
                        connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    statement.setString(1, nextNumber(connection));
                    setFields(statement, appointment, 2);
                    statement.setString(7, appointment.reason());
                    statement.setLong(8, createdBy);
                    statement.executeUpdate();
                    try (ResultSet keys = statement.getGeneratedKeys()) {
                        if (!keys.next())
                            throw new SQLException("Appointment number was not generated.");
                        id = keys.getLong(1);
                    }
                }
                connection.commit();
                return findById(id).orElseThrow();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    public Appointment update(Appointment appointment, long updatedBy) throws SQLException {
        String sql =
                """
                UPDATE appointments
                SET patient_id = ?, dentist_id = ?, primary_treatment_id = ?,
                    scheduled_start = ?, scheduled_end = ?, reason = ?, updated_by = ?
                WHERE appointment_id = ? AND status NOT IN ('COMPLETED', 'CANCELLED')
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            setFields(statement, appointment, 1);
            statement.setString(6, blankToNull(appointment.reason()));
            statement.setLong(7, updatedBy);
            statement.setLong(8, appointment.id());
            if (statement.executeUpdate() != 1) {
                throw new SQLException(
                        "Completed or cancelled appointments cannot be rescheduled.");
            }
        }
        return findById(appointment.id()).orElseThrow();
    }

    public void changeStatus(
            long appointmentId, String status, String cancellationReason, long updatedBy)
            throws SQLException {
        String sql =
                """
                UPDATE appointments
                SET status = ?, cancellation_reason = ?, updated_by = ?
                WHERE appointment_id = ?
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, status);
            statement.setString(2, blankToNull(cancellationReason));
            statement.setLong(3, updatedBy);
            statement.setLong(4, appointmentId);
            if (statement.executeUpdate() != 1)
                throw new SQLException("Appointment was not found.");
        }
    }

    private void setFields(PreparedStatement statement, Appointment appointment, int start)
            throws SQLException {
        statement.setLong(start, appointment.patientId());
        statement.setLong(start + 1, appointment.dentistId());
        if (appointment.treatmentId() == null) statement.setNull(start + 2, Types.BIGINT);
        else statement.setLong(start + 2, appointment.treatmentId());
        statement.setTimestamp(start + 3, Timestamp.valueOf(appointment.scheduledStart()));
        statement.setTimestamp(start + 4, Timestamp.valueOf(appointment.scheduledEnd()));
    }

    private String nextNumber(Connection connection) throws SQLException {
        String sql =
                "SELECT COALESCE(MAX(CAST(SUBSTRING(appointment_number, 5) AS UNSIGNED)), 0) + 1"
                        + " FROM appointments";
        try (Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery(sql)) {
            result.next();
            return "APT-" + String.format("%04d", result.getLong(1));
        }
    }

    private Appointment map(ResultSet result) throws SQLException {
        long treatmentId = result.getLong("primary_treatment_id");
        boolean treatmentMissing = result.wasNull();
        return new Appointment(
                result.getLong("appointment_id"),
                result.getString("appointment_number"),
                result.getLong("patient_id"),
                result.getString("patient_number"),
                result.getString("patient_name"),
                result.getLong("dentist_id"),
                result.getString("dentist_name"),
                treatmentMissing ? null : treatmentId,
                result.getString("treatment_name"),
                result.getTimestamp("scheduled_start").toLocalDateTime(),
                result.getTimestamp("scheduled_end").toLocalDateTime(),
                result.getString("status"),
                result.getString("reason"));
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
