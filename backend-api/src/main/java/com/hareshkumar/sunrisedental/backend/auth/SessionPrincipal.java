package com.hareshkumar.sunrisedental.backend.auth;

import com.hareshkumar.sunrisedental.domain.RoleCode;

public record SessionPrincipal(long userId, String username, RoleCode role) {
}
