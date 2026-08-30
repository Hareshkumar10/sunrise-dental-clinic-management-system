package sunrise.dental.clinic.dao;

import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.Dentist;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/** Contains the SQL statements used for dentist CRUD operations. */
public final class DentistDao {

    public List<Dentist> findAll(String searchText) throws SQLException {
        String search = searchText == null ? "" : searchText.trim();
        String sql = """
                SELECT dentist_id, dentist_code, full_name, specialization,
                       registration_number, contact_number, email,
                       consultation_fee, active
                FROM dentists
                WHERE ? = '' OR dentist_code LIKE ? OR full_name LIKE ?
                      OR COALESCE(specialization, '') LIKE ?
                ORDER BY active DESC, full_name
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            String pattern = "%" + search + "%";
            statement.setString(1, search);
            statement.setString(2, pattern);
            statement.setString(3, pattern);
            statement.setString(4, pattern);
            try (ResultSet result = statement.executeQuery()) {
                List<Dentist> dentists = new ArrayList<>();
                while (result.next()) dentists.add(map(result));
                return dentists;
            }
        }
    }

    public Dentist insert(Dentist dentist) throws SQLException {
        String sql = """
                INSERT INTO dentists
                    (dentist_code, full_name, specialization, registration_number,
                     contact_number, email, consultation_fee, active)
                VALUES (?, ?, ?, ?, ?, ?, ?, TRUE)
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setFields(statement, dentist);
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (!keys.next()) throw new SQLException("Dentist ID was not generated.");
                return new Dentist(keys.getLong(1), dentist.getCode(), dentist.getFullName(),
                        dentist.getSpecialization(), dentist.getRegistrationNumber(),
                        dentist.getContactNumber(), dentist.getEmail(),
                        dentist.getConsultationFee(), true);
            }
        }
    }

    public void update(Dentist dentist) throws SQLException {
        String sql = """
                UPDATE dentists SET dentist_code=?, full_name=?, specialization=?,
                    registration_number=?, contact_number=?, email=?, consultation_fee=?
                WHERE dentist_id=?
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            setFields(statement, dentist);
            statement.setLong(8, dentist.getId());
            if (statement.executeUpdate() != 1) throw new SQLException("Dentist was not found.");
        }
    }

    public void setActive(long dentistId, boolean active) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(
                        "UPDATE dentists SET active=? WHERE dentist_id=?")) {
            statement.setBoolean(1, active);
            statement.setLong(2, dentistId);
            if (statement.executeUpdate() != 1) throw new SQLException("Dentist was not found.");
        }
    }

    private void setFields(PreparedStatement statement, Dentist dentist) throws SQLException {
        statement.setString(1, dentist.getCode());
        statement.setString(2, dentist.getFullName());
        statement.setString(3, dentist.getSpecialization());
        statement.setString(4, dentist.getRegistrationNumber());
        statement.setString(5, dentist.getContactNumber());
        statement.setString(6, dentist.getEmail());
        statement.setBigDecimal(7, dentist.getConsultationFee());
    }

    private Dentist map(ResultSet result) throws SQLException {
        return new Dentist(result.getLong("dentist_id"), result.getString("dentist_code"),
                result.getString("full_name"), result.getString("specialization"),
                result.getString("registration_number"), result.getString("contact_number"),
                result.getString("email"), result.getBigDecimal("consultation_fee"),
                result.getBoolean("active"));
    }
}
