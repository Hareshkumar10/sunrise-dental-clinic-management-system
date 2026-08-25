package sunrise.dental.clinic.model;

import java.time.LocalDateTime;

public record User(
        long id,
        String username,
        String passwordHash,
        String fullName,
        String email,
        String roleCode,
        String roleName,
        String accountStatus,
        boolean active,
        int failedLoginAttempts,
        LocalDateTime lockedUntil,
        LocalDateTime lastLoginAt) {}
