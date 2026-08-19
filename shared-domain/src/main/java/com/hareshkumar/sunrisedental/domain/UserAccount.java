package com.hareshkumar.sunrisedental.domain;

import com.hareshkumar.sunrisedental.domain.validation.DomainValidation;
import java.time.LocalDateTime;

public final class UserAccount {
    private final Long id;
    private final RoleCode role;
    private final String username;
    private final String passwordHash;
    private final String fullName;
    private final String email;
    private final String phoneNumber;
    private final boolean emailVerified;
    private final boolean phoneVerified;
    private final AccountStatus status;
    private final int failedLoginAttempts;
    private final LocalDateTime lockedUntil;

    public UserAccount(Long id, RoleCode role, String username, String passwordHash, String fullName,
                       String email, boolean active, int failedLoginAttempts, LocalDateTime lockedUntil) {
        this(id, role, username, passwordHash, fullName, email, null, false, false,
                active ? AccountStatus.ACTIVE : AccountStatus.DEACTIVATED,
                failedLoginAttempts, lockedUntil);
    }

    public UserAccount(Long id, RoleCode role, String username, String passwordHash, String fullName,
                       String email, String phoneNumber, boolean emailVerified, boolean phoneVerified,
                       AccountStatus status, int failedLoginAttempts, LocalDateTime lockedUntil) {
        if (role == null) throw new IllegalArgumentException("Role is required");
        if (status == null) throw new IllegalArgumentException("Account status is required");
        if (failedLoginAttempts < 0 || failedLoginAttempts > 20) {
            throw new IllegalArgumentException("Failed login attempts must be between 0 and 20");
        }
        this.id = id;
        this.role = role;
        this.username = DomainValidation.required(username, "Username", 50);
        this.passwordHash = DomainValidation.required(passwordHash, "Password hash", 100);
        this.fullName = DomainValidation.required(fullName, "Full name", 120);
        this.email = DomainValidation.email(email);
        this.phoneNumber = DomainValidation.phone(phoneNumber, "Phone number", false);
        this.emailVerified = emailVerified;
        this.phoneVerified = phoneVerified;
        this.status = status;
        this.failedLoginAttempts = failedLoginAttempts;
        this.lockedUntil = lockedUntil;
    }

    public boolean isLockedAt(LocalDateTime time) {
        return status == AccountStatus.LOCKED || (lockedUntil != null && lockedUntil.isAfter(time));
    }
    public boolean canLoginAt(LocalDateTime time) { return status.permitsLogin() && !isLockedAt(time); }
    public Long getId() { return id; }
    public RoleCode getRole() { return role; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public boolean isEmailVerified() { return emailVerified; }
    public boolean isPhoneVerified() { return phoneVerified; }
    public AccountStatus getStatus() { return status; }
    public PermissionTier getPermissionTier() { return PermissionTier.fromRole(role); }
    public boolean isActive() { return status == AccountStatus.ACTIVE; }
    public int getFailedLoginAttempts() { return failedLoginAttempts; }
    public LocalDateTime getLockedUntil() { return lockedUntil; }
}
