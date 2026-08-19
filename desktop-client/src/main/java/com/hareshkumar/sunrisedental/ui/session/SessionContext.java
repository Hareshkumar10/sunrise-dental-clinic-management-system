package com.hareshkumar.sunrisedental.ui.session;

import com.hareshkumar.sunrisedental.domain.RoleCode;

public final class SessionContext {
    private long userId;
    private String displayName;
    private RoleCode role;
    private String accessToken;

    public boolean isAuthenticated() {
        return role != null;
    }

    public void signIn(long userId, String displayName, RoleCode role, String accessToken) {
        this.userId = userId;
        this.displayName = displayName;
        this.role = role;
        this.accessToken = accessToken;
    }

    public void clear() {
        userId = 0;
        displayName = null;
        role = null;
        accessToken = null;
    }

    public long userId() { return userId; }

    public String displayName() {
        return displayName;
    }

    public RoleCode role() {
        return role;
    }

    public String accessToken() { return accessToken; }
}
