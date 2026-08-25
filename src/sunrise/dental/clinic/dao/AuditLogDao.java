package sunrise.dental.clinic.dao;

import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.AuditLog;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Stores and retrieves application audit-history entries. */
public final class AuditLogDao {

    public void insert(
            Long userId, String actionType, String entityType, String entityId, String summary)
            throws SQLException {
        String sql =
                """
                INSERT INTO audit_logs
                    (user_id, action_type, entity_type, entity_id, action_summary)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            if (userId == null) {
                statement.setNull(1, java.sql.Types.BIGINT);
            } else {
                statement.setLong(1, userId);
            }
            statement.setString(2, actionType);
            statement.setString(3, entityType);
            statement.setString(4, entityId);
            statement.setString(5, summary);
            statement.executeUpdate();
        }
    }

    public List<AuditLog> findRecent(int limit) throws SQLException {
        return find(null, null, "", "", "", limit);
    }

    public List<AuditLog> find(
            LocalDate fromDate,
            LocalDate toDate,
            String username,
            String actionType,
            String entityType,
            int limit)
            throws SQLException {
        String sql =
                """
                SELECT a.audit_id, a.user_id, u.username, a.action_type, a.entity_type,
                       a.entity_id, a.action_summary, a.created_at
                FROM audit_logs a
                LEFT JOIN users u ON u.user_id = a.user_id
                WHERE (? IS NULL OR DATE(a.created_at) >= ?)
                  AND (? IS NULL OR DATE(a.created_at) <= ?)
                  AND (? = '' OR COALESCE(u.username, '') LIKE ?)
                  AND (? = '' OR a.action_type = ?)
                  AND (? = '' OR a.entity_type = ?)
                ORDER BY a.created_at DESC, a.audit_id DESC
                LIMIT ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            setNullableDate(statement, 1, fromDate);
            setNullableDate(statement, 2, fromDate);
            setNullableDate(statement, 3, toDate);
            setNullableDate(statement, 4, toDate);
            String cleanUsername = username == null ? "" : username.trim();
            statement.setString(5, cleanUsername);
            statement.setString(6, "%" + cleanUsername + "%");
            String cleanAction = actionType == null ? "" : actionType.trim();
            statement.setString(7, cleanAction);
            statement.setString(8, cleanAction);
            String cleanEntity = entityType == null ? "" : entityType.trim();
            statement.setString(9, cleanEntity);
            statement.setString(10, cleanEntity);
            statement.setInt(11, limit);
            try (ResultSet result = statement.executeQuery()) {
                List<AuditLog> entries = new ArrayList<>();
                while (result.next()) {
                    long userId = result.getLong("user_id");
                    boolean anonymousUser = result.wasNull();
                    entries.add(
                            new AuditLog(
                                    result.getLong("audit_id"),
                                    anonymousUser ? null : userId,
                                    result.getString("username"),
                                    result.getString("action_type"),
                                    result.getString("entity_type"),
                                    result.getString("entity_id"),
                                    result.getString("action_summary"),
                                    result.getTimestamp("created_at").toLocalDateTime()));
                }
                return entries;
            }
        }
    }

    private void setNullableDate(PreparedStatement statement, int index, LocalDate value)
            throws SQLException {
        if (value == null) {
            statement.setNull(index, java.sql.Types.DATE);
        } else {
            statement.setDate(index, Date.valueOf(value));
        }
    }
}
