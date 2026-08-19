package com.hareshkumar.sunrisedental.backend.auth;

import com.hareshkumar.sunrisedental.domain.AccountStatus;
import com.hareshkumar.sunrisedental.domain.RoleCode;
import java.time.LocalDateTime;

record UserLoginRecord(long userId, String username, String passwordHash, String fullName,
                       RoleCode role, AccountStatus status, int failedAttempts,
                       LocalDateTime lockedUntil) {
}
