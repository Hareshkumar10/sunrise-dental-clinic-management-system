package sunrise.dental.clinic.model;

import java.time.LocalDateTime;

/** Stores the user details read from the database. */
public class User {
    private final long id;
    private final String username;
    private final String passwordHash;
    private final String fullName;
    private final String email;
    private final String roleCode;
    private final String roleName;
    private final String accountStatus;
    private final boolean active;
    private final int failedLoginAttempts;
    private final LocalDateTime lockedUntil;
    private final LocalDateTime lastLoginAt;

    public User(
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
            LocalDateTime lastLoginAt) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.email = email;
        this.roleCode = roleCode;
        this.roleName = roleName;
        this.accountStatus = accountStatus;
        this.active = active;
        this.failedLoginAttempts = failedLoginAttempts;
        this.lockedUntil = lockedUntil;
        this.lastLoginAt = lastLoginAt;
    }

    public long id() { return id; }
    public String username() { return username; }
    public String passwordHash() { return passwordHash; }
    public String fullName() { return fullName; }
    public String email() { return email; }
    public String roleCode() { return roleCode; }
    public String roleName() { return roleName; }
    public String accountStatus() { return accountStatus; }
    public boolean active() { return active; }
    public int failedLoginAttempts() { return failedLoginAttempts; }
    public LocalDateTime lockedUntil() { return lockedUntil; }
    public LocalDateTime lastLoginAt() { return lastLoginAt; }
}
