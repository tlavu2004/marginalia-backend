package com.bookreviewhub.backend.domain.account.enums;

public enum Role {
    USER,
    MODERATOR,
    ADMIN;

    public boolean isUser() {
        return this == USER;
    }

    public boolean isModerator() {
        return this == MODERATOR;
    }

    public boolean isAdmin() {
        return this == ADMIN;
    }

    public boolean isAtLeastModerator() {
        return this == MODERATOR || this == ADMIN;
    }
}
