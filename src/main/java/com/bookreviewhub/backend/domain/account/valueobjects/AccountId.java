package com.bookreviewhub.backend.domain.account.valueobjects;

import lombok.NonNull;

import java.io.Serializable;
import java.util.Objects;

public record AccountId(Long value) implements Serializable {

    // Constructors
    public AccountId {
        Objects.requireNonNull(value, "accountId cannot be null.");
        requireAccountId(value);
    }

    // Static factory methods
    public static AccountId of(Long value) {
        return new AccountId(value);
    }

    // Overrides
    @Override
    @NonNull
    public String toString() {
        return String.valueOf(value);
    }

    // Private helpers
    private static void requireAccountId(Long value) {
        if (value <= 0) {
            throw new IllegalArgumentException("accountId must be a positive non-null value.");
        }
    }
}
