package com.hareshkumar.sunrisedental.backend.auth;

import com.hareshkumar.sunrisedental.domain.RoleCode;
import java.time.LocalDateTime;

public record LoginResponse(
        long userId,
        String displayName,
        RoleCode role,
        String accessToken,
        LocalDateTime expiresAt) {
}
