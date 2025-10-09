package com.bookreviewhub.backend.domain.account.enums;

public enum Provider {
    LOCAL,
    GOOGLE,
    FACEBOOK;

    public boolean isLocal() {
        return this == LOCAL;
    }

    public  boolean isGoogle() {
        return this == GOOGLE;
    }

    public  boolean isFacebook() {
        return this == FACEBOOK;
    }

    public boolean isSocial() {
        return this == GOOGLE || this == FACEBOOK;
    }
}
