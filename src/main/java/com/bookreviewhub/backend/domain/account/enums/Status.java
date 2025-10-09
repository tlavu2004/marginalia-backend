package com.bookreviewhub.backend.domain.account.enums;

public enum Status {
    ACTIVE,
    INACTIVE,
    BANNED;

    public boolean isActive() {
        return this == ACTIVE;
    }

    public boolean isInactive() {
        return this == INACTIVE;
    }

    public boolean isBanned() {
        return this == BANNED;
    }
}
