package sunrise.dental.clinic.dao;

import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.User;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public final class UserDao {
    public void updateAccount(long userId, String fullName, String roleCode) throws SQLException {
        String sql =
                "UPDATE users u JOIN roles r ON r.role_code=? SET u.full_name=?,u.role_id=r.role_id"
                        + " WHERE u.user_id=? AND u.username<>'admin'";
        try (Connection c = DatabaseConnection.getConnection();
                PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, roleCode);
            p.setString(2, fullName);
            p.setLong(3, userId);
            if (p.executeUpdate() != 1)
                throw new SQLException("The administrator account cannot be edited here.");
        }
    }

    public void setActive(long userId, boolean active) throws SQLException {
        String sql =
                "UPDATE users SET active=?,account_status=? WHERE user_id=? AND username<>'admin'";
        try (Connection c = DatabaseConnection.getConnection();
                PreparedStatement p = c.prepareStatement(sql)) {
            p.setBoolean(1, active);
            p.setString(2, active ? "ACTIVE" : "DEACTIVATED");
            p.setLong(3, userId);
            if (p.executeUpdate() != 1)
                throw new SQLException("The administrator account cannot be disabled.");
        }
    }

    public void resetPassword(long userId, String hash) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection();
                PreparedStatement p =
                        c.prepareStatement(
                                "UPDATE users SET"
                                    + " password_hash=?,failed_login_attempts=0,locked_until=NULL,password_changed_at=NOW()"
                                    + " WHERE user_id=? AND username<>'admin'")) {
            p.setString(1, hash);
            p.setLong(2, userId);
            if (p.executeUpdate() != 1)
                throw new SQLException("The administrator password cannot be reset here.");
        }
    }

    public void changeOwnPassword(long userId, String hash) throws SQLException {
        String sql = """
                UPDATE users
                SET password_hash=?, failed_login_attempts=0, locked_until=NULL,
                    password_changed_at=NOW()
                WHERE user_id=? AND active=TRUE
                """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, hash);
            statement.setLong(2, userId);
            if (statement.executeUpdate() != 1)
                throw new SQLException("The current account could not be updated.");
        }
    }

    private static final String USER_SELECT =
            """
            SELECT u.user_id,u.username,u.password_hash,u.full_name,u.email,
                   r.role_code,r.role_name,u.account_status,u.active,
                   u.failed_login_attempts,u.locked_until,u.last_login_at
            FROM users u JOIN roles r ON r.role_id=u.role_id\
            """;

    public Optional<User> findByUsername(String username) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection();
                PreparedStatement p =
                        c.prepareStatement(USER_SELECT + " WHERE LOWER(u.username)=LOWER(?)")) {
            p.setString(1, username);
            try (ResultSet r = p.executeQuery()) {
                return r.next() ? Optional.of(map(r)) : Optional.empty();
            }
        }
    }

    public List<User> findAll() throws SQLException {
        List<User> users = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
                PreparedStatement p = c.prepareStatement(USER_SELECT + " ORDER BY u.full_name");
                ResultSet r = p.executeQuery()) {
            while (r.next()) users.add(map(r));
        }
        return users;
    }

    public void recordSuccessfulLogin(long id) throws SQLException {
        update(
                "UPDATE users SET failed_login_attempts=0,locked_until=NULL,last_login_at=NOW()"
                        + " WHERE user_id=?",
                id);
    }

    public void unlockExpiredAccount(long id) throws SQLException {
        update(
                "UPDATE users SET failed_login_attempts=0,locked_until=NULL,account_status='ACTIVE'"
                        + " WHERE user_id=?",
                id);
    }

    public void recordFailedLogin(User user) throws SQLException {
        int attempts = Math.min(user.failedLoginAttempts() + 1, 20);
        LocalDateTime until = attempts >= 5 ? LocalDateTime.now().plusMinutes(15) : null;
        try (Connection c = DatabaseConnection.getConnection();
                PreparedStatement p =
                        c.prepareStatement(
                                "UPDATE users SET"
                                        + " failed_login_attempts=?,locked_until=?,account_status=?"
                                        + " WHERE user_id=?")) {
            p.setInt(1, attempts);
            if (until == null) p.setNull(2, Types.TIMESTAMP);
            else p.setTimestamp(2, Timestamp.valueOf(until));
            p.setString(3, until == null ? user.accountStatus() : "LOCKED");
            p.setLong(4, user.id());
            p.executeUpdate();
        }
    }

    public void ensureDefaultAdministrator(String hash) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection()) {
            c.setAutoCommit(false);
            try {
                long role = findRoleId(c, "ADMIN");
                try (PreparedStatement p =
                                c.prepareStatement(
                                        "SELECT user_id,password_hash FROM users WHERE"
                                                + " username='admin' FOR UPDATE");
                        ResultSet r = p.executeQuery()) {
                    if (!r.next()) insertAdmin(c, role, hash);
                    else if (r.getString("password_hash").contains("DATABASE.FIXTURE"))
                        updateAdmin(c, r.getLong("user_id"), role, hash);
                }
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }

    public long findRoleId(Connection c, String code) throws SQLException {
        try (PreparedStatement p =
                c.prepareStatement("SELECT role_id FROM roles WHERE role_code=?")) {
            p.setString(1, code);
            try (ResultSet r = p.executeQuery()) {
                if (!r.next()) throw new SQLException("Unknown role: " + code);
                return r.getLong(1);
            }
        }
    }

    public long findAdministratorId(Connection c) throws SQLException {
        try (PreparedStatement p =
                        c.prepareStatement(
                                "SELECT u.user_id FROM users u JOIN roles r ON r.role_id=u.role_id"
                                        + " WHERE r.role_code='ADMIN' AND u.active=TRUE ORDER BY"
                                        + " u.user_id LIMIT 1");
                ResultSet r = p.executeQuery()) {
            if (!r.next()) throw new SQLException("No active administrator account is available.");
            return r.getLong(1);
        }
    }

    private void insertAdmin(Connection c, long role, String hash) throws SQLException {
        try (PreparedStatement p =
                c.prepareStatement(
                        """
                        INSERT INTO users
                            (role_id, username, password_hash, full_name, email,
                             active, email_verified, account_status, password_changed_at)
                        VALUES (?, 'admin', ?, 'System Administrator',
                                'admin@sunrisedental.local', TRUE, TRUE, 'ACTIVE', NOW())
                        """)) {
            p.setLong(1, role);
            p.setString(2, hash);
            p.executeUpdate();
        }
    }

    private void updateAdmin(Connection c, long id, long role, String hash) throws SQLException {
        try (PreparedStatement p =
                c.prepareStatement(
                        "UPDATE users SET"
                            + " role_id=?,password_hash=?,active=TRUE,account_status='ACTIVE',password_changed_at=NOW()"
                            + " WHERE user_id=?")) {
            p.setLong(1, role);
            p.setString(2, hash);
            p.setLong(3, id);
            p.executeUpdate();
        }
    }

    private void update(String sql, long id) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection();
                PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, id);
            p.executeUpdate();
        }
    }

    private User map(ResultSet r) throws SQLException {
        return new User(
                r.getLong("user_id"),
                r.getString("username"),
                r.getString("password_hash"),
                r.getString("full_name"),
                r.getString("email"),
                r.getString("role_code"),
                r.getString("role_name"),
                r.getString("account_status"),
                r.getBoolean("active"),
                r.getInt("failed_login_attempts"),
                time(r.getTimestamp("locked_until")),
                time(r.getTimestamp("last_login_at")));
    }

    private LocalDateTime time(Timestamp t) {
        return t == null ? null : t.toLocalDateTime();
    }
}
