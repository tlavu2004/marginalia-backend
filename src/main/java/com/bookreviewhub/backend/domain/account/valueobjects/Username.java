package com.bookreviewhub.backend.domain.account.valueobjects;

import lombok.NonNull;

import java.util.Objects;
import java.util.regex.Pattern;

public record Username(String value) {

    // Regex patterns
    private static final Pattern USERNAME_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9_]{3,20}$"
    );

    // Constructors
    public Username {
        Objects.requireNonNull(value, "username cannot be null.");
        requireValidUsername(value);
    }

    // Static factory methods
    public static Username of(String value) {
        return new Username(value);
    }

    // Overrides
    @Override
    @NonNull
    public String toString() {
        return value;
    }

    // Business methods
    public String normalized() {
        return value.toLowerCase();
    }

    // Private helpers
    private static void requireValidUsername(String value) {
        if (!USERNAME_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException(
                    "Invalid username format: " + value +
                    ". Username must be 3–20 characters long, only letters, numbers, and underscores allowed."
            );
        }
    }
}
