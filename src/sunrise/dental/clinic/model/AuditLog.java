package sunrise.dental.clinic.model;

import java.time.LocalDateTime;

/** Stores one audit-history entry. */
public record AuditLog(
        long id,
        Long userId,
        String username,
        String actionType,
        String entityType,
        String entityId,
        String summary,
        LocalDateTime createdAt) {}
