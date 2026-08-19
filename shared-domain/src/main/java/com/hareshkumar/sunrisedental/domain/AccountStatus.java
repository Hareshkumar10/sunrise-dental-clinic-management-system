package com.hareshkumar.sunrisedental.domain;

public enum AccountStatus {
    PENDING_VERIFICATION,
    ACTIVE,
    LOCKED,
    SUSPENDED,
    DEACTIVATED,
    DELETION_PENDING,
    DELETED;

    public boolean permitsLogin() {
        return this == ACTIVE;
    }
}
