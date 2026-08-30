package sunrise.dental.clinic.model;

import java.time.LocalDateTime;

/** Stores one activity-history entry. */
public class AuditLog {
    private final long id;
    private final Long userId;
    private final String username;
    private final String actionType;
    private final String entityType;
    private final String entityId;
    private final String summary;
    private final LocalDateTime createdAt;

    public AuditLog(
            long id, Long userId, String username, String actionType, String entityType,
            String entityId, String summary, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.username = username;
        this.actionType = actionType;
        this.entityType = entityType;
        this.entityId = entityId;
        this.summary = summary;
        this.createdAt = createdAt;
    }

    public long id() { return id; }
    public Long userId() { return userId; }
    public String username() { return username; }
    public String actionType() { return actionType; }
    public String entityType() { return entityType; }
    public String entityId() { return entityId; }
    public String summary() { return summary; }
    public LocalDateTime createdAt() { return createdAt; }
}
