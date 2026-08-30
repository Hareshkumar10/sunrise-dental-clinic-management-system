package sunrise.dental.clinic.dao;

import sunrise.dental.clinic.database.DatabaseConnection;

import java.sql.*;
import java.util.*;

public final class AccountRequestDao {
    public static class AccountRequest {
        private final long id;
        private final String fullName;
        private final String username;
        private final String email;
        private final String passwordHash;
        private final String requestedRoleCode;
        private final String status;

        public AccountRequest(long id, String fullName, String username, String email,
                String passwordHash, String requestedRoleCode, String status) {
            this.id = id;
            this.fullName = fullName;
            this.username = username;
            this.email = email;
            this.passwordHash = passwordHash;
            this.requestedRoleCode = requestedRoleCode;
            this.status = status;
        }

        public long id() { return id; }
        public String fullName() { return fullName; }
        public String username() { return username; }
        public String email() { return email; }
        public String passwordHash() { return passwordHash; }
        public String requestedRoleCode() { return requestedRoleCode; }
        public String status() { return status; }
    }

    public boolean usernameOrEmailExists(String username, String email) throws SQLException {
        String sql =
                "SELECT 1 FROM users WHERE LOWER(username)=LOWER(?) OR LOWER(email)=LOWER(?) UNION"
                        + " ALL SELECT 1 FROM account_requests WHERE request_status='PENDING' AND"
                        + " (LOWER(username)=LOWER(?) OR LOWER(email)=LOWER(?)) LIMIT 1";
        try (Connection c = DatabaseConnection.getConnection();
                PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, username);
            p.setString(2, email);
            p.setString(3, username);
            p.setString(4, email);
            try (ResultSet r = p.executeQuery()) {
                return r.next();
            }
        }
    }

    public long create(String name, String username, String email, String hash, String role)
            throws SQLException {
        try (Connection c = DatabaseConnection.getConnection();
                PreparedStatement p =
                        c.prepareStatement(
                                "INSERT INTO"
                                    + " account_requests(full_name,username,email,password_hash,requested_role_code,request_status)"
                                    + " VALUES(?,?,?,?,?,'PENDING')",
                                Statement.RETURN_GENERATED_KEYS)) {
            p.setString(1, name);
            p.setString(2, username);
            p.setString(3, email);
            p.setString(4, hash);
            p.setString(5, role);
            p.executeUpdate();
            try (ResultSet r = p.getGeneratedKeys()) {
                if (!r.next()) throw new SQLException("Request number was not generated.");
                return r.getLong(1);
            }
        }
    }

    public List<AccountRequest> findPending() throws SQLException {
        List<AccountRequest> list = new ArrayList<>();
        String sql =
                "SELECT"
                    + " account_request_id,full_name,username,email,password_hash,requested_role_code,request_status"
                    + " FROM account_requests WHERE request_status='PENDING' ORDER BY requested_at";
        try (Connection c = DatabaseConnection.getConnection();
                PreparedStatement p = c.prepareStatement(sql);
                ResultSet r = p.executeQuery()) {
            while (r.next()) list.add(map(r));
        }
        return list;
    }

    public void approve(long id, String role, UserDao users) throws SQLException {
        review(id, role, true, users);
    }

    public void reject(long id, UserDao users) throws SQLException {
        review(id, null, false, users);
    }

    private void review(long id, String role, boolean approved, UserDao users) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection()) {
            c.setAutoCommit(false);
            try {
                AccountRequest request = findForUpdate(c, id);
                long reviewer = users.findAdministratorId(c);
                Long roleId = approved ? users.findRoleId(c, role) : null;
                if (approved) insertUser(c, request, roleId);
                updateReview(
                        c,
                        id,
                        approved ? "APPROVED" : "REJECTED",
                        roleId,
                        reviewer,
                        approved ? null : "Request rejected by administrator.");
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }

    private AccountRequest findForUpdate(Connection c, long id) throws SQLException {
        try (PreparedStatement p =
                c.prepareStatement(
                        "SELECT"
                            + " account_request_id,full_name,username,email,password_hash,requested_role_code,request_status"
                            + " FROM account_requests WHERE account_request_id=? AND"
                            + " request_status='PENDING' FOR UPDATE")) {
            p.setLong(1, id);
            try (ResultSet r = p.executeQuery()) {
                if (!r.next()) throw new SQLException("The account request is no longer pending.");
                return map(r);
            }
        }
    }

    private void insertUser(Connection c, AccountRequest r, long role) throws SQLException {
        try (PreparedStatement p =
                c.prepareStatement(
                        """
                        INSERT INTO users
                            (role_id, username, password_hash, full_name, email,
                             active, email_verified, account_status, password_changed_at)
                        VALUES (?, ?, ?, ?, ?, TRUE, TRUE, 'ACTIVE', NOW())
                        """)) {
            p.setLong(1, role);
            p.setString(2, r.username());
            p.setString(3, r.passwordHash());
            p.setString(4, r.fullName());
            p.setString(5, r.email());
            p.executeUpdate();
        }
    }

    private void updateReview(
            Connection c, long id, String status, Long role, long reviewer, String reason)
            throws SQLException {
        try (PreparedStatement p =
                c.prepareStatement(
                        "UPDATE account_requests SET"
                            + " request_status=?,approved_role_id=?,reviewed_by=?,reviewed_at=NOW(),rejection_reason=?"
                            + " WHERE account_request_id=?")) {
            p.setString(1, status);
            if (role == null) p.setNull(2, Types.BIGINT);
            else p.setLong(2, role);
            p.setLong(3, reviewer);
            p.setString(4, reason);
            p.setLong(5, id);
            p.executeUpdate();
        }
    }

    private AccountRequest map(ResultSet r) throws SQLException {
        return new AccountRequest(
                r.getLong("account_request_id"),
                r.getString("full_name"),
                r.getString("username"),
                r.getString("email"),
                r.getString("password_hash"),
                r.getString("requested_role_code"),
                r.getString("request_status"));
    }
}
