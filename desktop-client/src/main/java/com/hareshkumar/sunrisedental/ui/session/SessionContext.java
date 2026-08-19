package com.hareshkumar.sunrisedental.ui.session;

import com.hareshkumar.sunrisedental.domain.RoleCode;

public final class SessionContext {
    private String displayName;
    private RoleCode role;

    public boolean isAuthenticated() {
        return role != null;
    }

    public void signIn(String displayName, RoleCode role) {
        this.displayName = displayName;
        this.role = role;
    }

    public void clear() {
        displayName = null;
        role = null;
    }

    public String displayName() {
        return displayName;
    }

    public RoleCode role() {
        return role;
    }
}
