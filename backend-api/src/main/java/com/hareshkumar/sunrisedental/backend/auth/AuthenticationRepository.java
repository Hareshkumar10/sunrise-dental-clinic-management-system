package com.hareshkumar.sunrisedental.backend.auth;

import com.hareshkumar.sunrisedental.domain.AccountStatus;
import com.hareshkumar.sunrisedental.domain.RoleCode;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AuthenticationRepository {
    private final JdbcTemplate jdbc;

    public AuthenticationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    Optional<UserLoginRecord> findByIdentifier(String identifier) {
        List<UserLoginRecord> matches = jdbc.query("""
                SELECT u.user_id, u.username, u.password_hash, u.full_name, r.role_code,
                       u.account_status, u.failed_login_attempts, u.locked_until
                FROM users u JOIN roles r ON r.role_id = u.role_id
                WHERE LOWER(u.username) = LOWER(?) OR LOWER(u.email) = LOWER(?) OR u.phone_number = ?
                LIMIT 1
                """, (rs, row) -> new UserLoginRecord(
                rs.getLong("user_id"), rs.getString("username"), rs.getString("password_hash"),
                rs.getString("full_name"), RoleCode.valueOf(rs.getString("role_code")),
                AccountStatus.valueOf(rs.getString("account_status")),
                rs.getInt("failed_login_attempts"),
                rs.getTimestamp("locked_until") == null ? null
                        : rs.getTimestamp("locked_until").toLocalDateTime()),
                identifier, identifier, identifier);
        return matches.stream().findFirst();
    }

    Optional<SessionPrincipal> findActiveSession(byte[] tokenHash) {
        List<SessionPrincipal> matches = jdbc.query("""
                SELECT u.user_id, u.username, r.role_code
                FROM user_sessions s
                JOIN users u ON u.user_id = s.user_id
                JOIN roles r ON r.role_id = u.role_id
                WHERE s.refresh_token_hash = ? AND s.revoked_at IS NULL
                  AND s.expires_at > NOW() AND u.account_status = 'ACTIVE'
                LIMIT 1
                """, (rs, row) -> new SessionPrincipal(rs.getLong("user_id"),
                rs.getString("username"), RoleCode.valueOf(rs.getString("role_code"))), tokenHash);
        if (!matches.isEmpty()) {
            jdbc.update("UPDATE user_sessions SET last_used_at=NOW() WHERE refresh_token_hash=?", tokenHash);
        }
        return matches.stream().findFirst();
    }

    void recordFailure(UserLoginRecord user, String identifier, String ip, String agent,
                       int attempts, LocalDateTime lockedUntil) {
        jdbc.update("UPDATE users SET failed_login_attempts=?, locked_until=?, account_status=? WHERE user_id=?",
                attempts, timestamp(lockedUntil), lockedUntil == null ? user.status().name() : "LOCKED", user.userId());
        recordAttempt(user.userId(), identifier, false,
                lockedUntil == null ? "INVALID_CREDENTIALS" : "ACCOUNT_LOCKED", ip, agent);
    }

    void recordUnknownFailure(String identifier, String ip, String agent) {
        recordAttempt(null, identifier, false, "INVALID_CREDENTIALS", ip, agent);
    }

    void recordSuccess(UserLoginRecord user, String identifier, String ip, String agent,
                       byte[] tokenHash, LocalDateTime expiresAt) {
        jdbc.update("UPDATE users SET failed_login_attempts=0, locked_until=NULL, account_status='ACTIVE', last_login_at=NOW() WHERE user_id=?",
                user.userId());
        jdbc.update("INSERT INTO user_sessions (user_id, refresh_token_hash, source_ip, user_agent, expires_at) VALUES (?, ?, ?, ?, ?)",
                user.userId(), tokenHash, ip, agent, Timestamp.valueOf(expiresAt));
        recordAttempt(user.userId(), identifier, true, null, ip, agent);
    }

    private void recordAttempt(Long userId, String identifier, boolean successful,
                               String reason, String ip, String agent) {
        jdbc.update("INSERT INTO login_attempts (user_id, login_identifier, successful, failure_reason, source_ip, user_agent) VALUES (?, ?, ?, ?, ?, ?)",
                userId, identifier, successful, reason, ip, agent);
    }

    private Timestamp timestamp(LocalDateTime value) {
        return value == null ? null : Timestamp.valueOf(value);
    }
}
