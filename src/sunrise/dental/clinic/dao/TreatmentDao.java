package sunrise.dental.clinic.dao;

import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.Treatment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/** Contains the SQL statements used for treatment CRUD operations. */
public final class TreatmentDao {

    public List<Treatment> findAll(String searchText) throws SQLException {
        String search = searchText == null ? "" : searchText.trim();
        String sql = """
                SELECT treatment_id, treatment_code, treatment_name, description,
                       standard_fee, estimated_minutes, active
                FROM treatments
                WHERE ? = '' OR treatment_code LIKE ? OR treatment_name LIKE ?
                ORDER BY active DESC, treatment_name
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            String pattern = "%" + search + "%";
            statement.setString(1, search);
            statement.setString(2, pattern);
            statement.setString(3, pattern);
            try (ResultSet result = statement.executeQuery()) {
                List<Treatment> treatments = new ArrayList<>();
                while (result.next()) treatments.add(map(result));
                return treatments;
            }
        }
    }

    public Treatment insert(Treatment treatment) throws SQLException {
        String sql = """
                INSERT INTO treatments
                    (treatment_code, treatment_name, description, standard_fee,
                     estimated_minutes, active)
                VALUES (?, ?, ?, ?, ?, TRUE)
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setFields(statement, treatment);
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (!keys.next()) throw new SQLException("Treatment ID was not generated.");
                return new Treatment(keys.getLong(1), treatment.getCode(), treatment.getName(),
                        treatment.getDescription(), treatment.getStandardFee(),
                        treatment.getEstimatedMinutes(), true);
            }
        }
    }

    public void update(Treatment treatment) throws SQLException {
        String sql = """
                UPDATE treatments SET treatment_code=?, treatment_name=?, description=?,
                    standard_fee=?, estimated_minutes=? WHERE treatment_id=?
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            setFields(statement, treatment);
            statement.setLong(6, treatment.getId());
            if (statement.executeUpdate() != 1) throw new SQLException("Treatment was not found.");
        }
    }

    public void setActive(long treatmentId, boolean active) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(
                        "UPDATE treatments SET active=? WHERE treatment_id=?")) {
            statement.setBoolean(1, active);
            statement.setLong(2, treatmentId);
            if (statement.executeUpdate() != 1) throw new SQLException("Treatment was not found.");
        }
    }

    private void setFields(PreparedStatement statement, Treatment treatment) throws SQLException {
        statement.setString(1, treatment.getCode());
        statement.setString(2, treatment.getName());
        statement.setString(3, treatment.getDescription());
        statement.setBigDecimal(4, treatment.getStandardFee());
        statement.setInt(5, treatment.getEstimatedMinutes());
    }

    private Treatment map(ResultSet result) throws SQLException {
        return new Treatment(result.getLong("treatment_id"), result.getString("treatment_code"),
                result.getString("treatment_name"), result.getString("description"),
                result.getBigDecimal("standard_fee"), result.getInt("estimated_minutes"),
                result.getBoolean("active"));
    }
}
