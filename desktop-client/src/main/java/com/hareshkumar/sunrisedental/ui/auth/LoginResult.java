package com.hareshkumar.sunrisedental.ui.auth;

import com.hareshkumar.sunrisedental.domain.RoleCode;

public record LoginResult(long userId, String displayName, RoleCode role,
                          String accessToken, String expiresAt) {
}
