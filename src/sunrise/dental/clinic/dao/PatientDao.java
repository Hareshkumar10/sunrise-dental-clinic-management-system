package sunrise.dental.clinic.dao;

import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.Patient;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Performs patient database operations using parameterised SQL. */
public final class PatientDao {

    private static final String SELECT_COLUMNS =
            """
            SELECT p.patient_id, p.patient_number, p.first_name, p.last_name,
                   p.date_of_birth, p.gender, p.address_line1, p.address_line2,
                   p.city, p.contact_number, p.email, p.emergency_contact_name,
                   p.emergency_contact_number, p.medical_notes, p.active,
                   MAX(a.scheduled_start) AS last_visit
            FROM patients p
            LEFT JOIN appointments a ON a.patient_id = p.patient_id
            """;

    public List<Patient> findActive(String searchText) throws SQLException {
        String term = searchText == null ? "" : searchText.trim();
        String sql =
                SELECT_COLUMNS
                        + """
                        WHERE p.active = TRUE
                          AND (? = '' OR p.patient_number LIKE ? OR p.first_name LIKE ?
                               OR p.last_name LIKE ? OR CONCAT(p.first_name, ' ', p.last_name) LIKE ?
                               OR p.contact_number LIKE ? OR COALESCE(p.email, '') LIKE ?)
                        GROUP BY p.patient_id
                        ORDER BY p.patient_id DESC
                        """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            String pattern = "%" + term + "%";
            statement.setString(1, term);
            for (int index = 2; index <= 7; index++) {
                statement.setString(index, pattern);
            }
            try (ResultSet result = statement.executeQuery()) {
                List<Patient> patients = new ArrayList<>();
                while (result.next()) {
                    patients.add(map(result));
                }
                return patients;
            }
        }
    }

    public List<Patient> findArchived(String searchText) throws SQLException {
        String term = searchText == null ? "" : searchText.trim();
        String sql = SELECT_COLUMNS + """
                WHERE p.active = FALSE
                  AND (? = '' OR p.patient_number LIKE ?
                       OR CONCAT(p.first_name, ' ', p.last_name) LIKE ?)
                GROUP BY p.patient_id
                ORDER BY p.patient_id DESC
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            String pattern = "%" + term + "%";
            statement.setString(1, term);
            statement.setString(2, pattern);
            statement.setString(3, pattern);
            try (ResultSet result = statement.executeQuery()) {
                List<Patient> patients = new ArrayList<>();
                while (result.next()) patients.add(map(result));
                return patients;
            }
        }
    }

    public Optional<Patient> findById(long patientId) throws SQLException {
        String sql = SELECT_COLUMNS + " WHERE p.patient_id = ? GROUP BY p.patient_id";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, patientId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(map(result)) : Optional.empty();
            }
        }
    }

    public Patient insert(Patient patient) throws SQLException {
        String sql =
                """
                INSERT INTO patients
                    (patient_number, first_name, last_name, date_of_birth, gender,
                     address_line1, address_line2, city, contact_number, email,
                     emergency_contact_name, emergency_contact_number, medical_notes)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                String patientNumber = nextPatientNumber(connection);
                long patientId;
                try (PreparedStatement statement =
                        connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    setEditableFields(statement, patientNumber, patient);
                    statement.executeUpdate();
                    try (ResultSet keys = statement.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("The patient number was not generated.");
                        }
                        patientId = keys.getLong(1);
                    }
                }
                connection.commit();
                return findById(patientId)
                        .orElseThrow(
                                () -> new SQLException("The saved patient could not be loaded."));
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    public Patient update(Patient patient) throws SQLException {
        String sql =
                """
                UPDATE patients
                SET first_name = ?, last_name = ?, date_of_birth = ?, gender = ?,
                    address_line1 = ?, address_line2 = ?, city = ?, contact_number = ?,
                    email = ?, emergency_contact_name = ?, emergency_contact_number = ?,
                    medical_notes = ?
                WHERE patient_id = ? AND active = TRUE
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            setNullableString(statement, 1, patient.firstName());
            setNullableString(statement, 2, patient.lastName());
            setNullableDate(statement, 3, patient.dateOfBirth());
            setNullableString(statement, 4, patient.gender());
            setNullableString(statement, 5, patient.addressLine1());
            setNullableString(statement, 6, patient.addressLine2());
            setNullableString(statement, 7, patient.city());
            setNullableString(statement, 8, patient.contactNumber());
            setNullableString(statement, 9, patient.email());
            setNullableString(statement, 10, patient.emergencyContactName());
            setNullableString(statement, 11, patient.emergencyContactNumber());
            setNullableString(statement, 12, patient.medicalNotes());
            statement.setLong(13, patient.id());
            if (statement.executeUpdate() != 1) {
                throw new SQLException("The patient is missing or has already been archived.");
            }
        }
        return findById(patient.id())
                .orElseThrow(() -> new SQLException("The updated patient could not be loaded."));
    }

    public boolean archive(long patientId) throws SQLException {
        String sql = "UPDATE patients SET active = FALSE WHERE patient_id = ? AND active = TRUE";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, patientId);
            return statement.executeUpdate() == 1;
        }
    }

    public boolean restore(long patientId) throws SQLException {
        String sql = "UPDATE patients SET active = TRUE WHERE patient_id = ? AND active = FALSE";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, patientId);
            return statement.executeUpdate() == 1;
        }
    }

    private String nextPatientNumber(Connection connection) throws SQLException {
        String sql =
                """
                SELECT COALESCE(MAX(CAST(SUBSTRING(patient_number, 4) AS UNSIGNED)), 0) + 1
                FROM patients
                """;
        try (Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery(sql)) {
            result.next();
            return "PT-" + String.format("%04d", result.getLong(1));
        }
    }

    private void setEditableFields(
            PreparedStatement statement, String patientNumber, Patient patient)
            throws SQLException {
        statement.setString(1, patientNumber);
        setNullableString(statement, 2, patient.firstName());
        setNullableString(statement, 3, patient.lastName());
        setNullableDate(statement, 4, patient.dateOfBirth());
        setNullableString(statement, 5, patient.gender());
        setNullableString(statement, 6, patient.addressLine1());
        setNullableString(statement, 7, patient.addressLine2());
        setNullableString(statement, 8, patient.city());
        setNullableString(statement, 9, patient.contactNumber());
        setNullableString(statement, 10, patient.email());
        setNullableString(statement, 11, patient.emergencyContactName());
        setNullableString(statement, 12, patient.emergencyContactNumber());
        setNullableString(statement, 13, patient.medicalNotes());
    }

    private void setNullableString(PreparedStatement statement, int index, String value)
            throws SQLException {
        if (value == null || value.isBlank()) {
            statement.setNull(index, Types.VARCHAR);
        } else {
            statement.setString(index, value.trim());
        }
    }

    private void setNullableDate(PreparedStatement statement, int index, java.time.LocalDate value)
            throws SQLException {
        if (value == null) {
            statement.setNull(index, Types.DATE);
        } else {
            statement.setDate(index, Date.valueOf(value));
        }
    }

    private Patient map(ResultSet result) throws SQLException {
        Date birthDate = result.getDate("date_of_birth");
        Timestamp lastVisit = result.getTimestamp("last_visit");
        LocalDateTime lastVisitTime = lastVisit == null ? null : lastVisit.toLocalDateTime();
        return new Patient(
                result.getLong("patient_id"),
                result.getString("patient_number"),
                result.getString("first_name"),
                result.getString("last_name"),
                birthDate == null ? null : birthDate.toLocalDate(),
                result.getString("gender"),
                result.getString("address_line1"),
                result.getString("address_line2"),
                result.getString("city"),
                result.getString("contact_number"),
                result.getString("email"),
                result.getString("emergency_contact_name"),
                result.getString("emergency_contact_number"),
                result.getString("medical_notes"),
                result.getBoolean("active"),
                lastVisitTime);
    }
}
