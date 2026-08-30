package sunrise.dental.clinic.service;

import sunrise.dental.clinic.dao.AuditLogDao;
import sunrise.dental.clinic.model.AuditLog;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Records important application events without interrupting completed clinic operations. */
public final class AuditService {

    private static final Logger LOGGER = Logger.getLogger(AuditService.class.getName());
    private static final AuditService INSTANCE = new AuditService();

    private final AuditLogDao auditLogDao = new AuditLogDao();

    private AuditService() {}

    public static AuditService getInstance() {
        return INSTANCE;
    }

    public void record(String action, String entityType, Object entityId, String summary) {
        recordForUser(SessionContext.getUserIdOrNull(), action, entityType, entityId, summary);
    }

    public void recordForUser(
            Long userId, String action, String entityType, Object entityId, String summary) {
        if (!isEnabled()) {
            return;
        }
        try {
            auditLogDao.insert(
                    userId,
                    required(action, "action", 40),
                    required(entityType, "entity type", 60),
                    optional(entityId, 80),
                    required(summary, "summary", 500));
        } catch (SQLException | IllegalArgumentException exception) {
            LOGGER.log(Level.WARNING, "Audit entry could not be recorded", exception);
        }
    }

    private boolean isEnabled() {
        return !"false".equalsIgnoreCase(System.getProperty("AUDIT_ENABLED", "true"));
    }

    public List<AuditLog> getRecent(int limit) throws SQLException {
        AccessControl.requireRole("Administrator");
        if (limit < 1 || limit > 500) {
            throw new IllegalArgumentException("Audit limit must be between 1 and 500.");
        }
        return auditLogDao.findRecent(limit);
    }

    public List<AuditLog> search(
            LocalDate fromDate,
            LocalDate toDate,
            String username,
            String actionType,
            String entityType,
            int limit)
            throws SQLException {
        AccessControl.requireRole("Administrator");
        if (fromDate != null && toDate != null && fromDate.isAfter(toDate)) {
            throw new IllegalArgumentException("From date cannot be after the To date.");
        }
        if (limit < 1 || limit > 500) {
            throw new IllegalArgumentException("Audit limit must be between 1 and 500.");
        }
        return auditLogDao.find(fromDate, toDate, username, actionType, entityType, limit);
    }

    private String required(String value, String field, int maximumLength) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Audit " + field + " is required.");
        }
        return truncate(value.trim(), maximumLength);
    }

    private String optional(Object value, int maximumLength) {
        return value == null ? null : truncate(value.toString().trim(), maximumLength);
    }

    private String truncate(String value, int maximumLength) {
        return value.length() <= maximumLength ? value : value.substring(0, maximumLength);
    }
}
