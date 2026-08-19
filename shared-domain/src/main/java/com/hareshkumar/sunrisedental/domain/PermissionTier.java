package com.hareshkumar.sunrisedental.domain;

public enum PermissionTier {
    STANDARD,
    ADMINISTRATOR;

    public static PermissionTier fromRole(RoleCode role) {
        if (role == null) {
            throw new IllegalArgumentException("Role is required");
        }
        return role == RoleCode.ADMIN ? ADMINISTRATOR : STANDARD;
    }
}
