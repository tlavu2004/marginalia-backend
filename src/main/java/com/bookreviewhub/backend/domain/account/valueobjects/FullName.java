package com.bookreviewhub.backend.domain.account.valueobjects;

import lombok.NonNull;

import java.io.Serializable;
import java.util.Objects;

public record FullName(
        String firstName,
        String middleName,
        String lastName
) implements Serializable {

    // Constructors
    public FullName {
        Objects.requireNonNull(firstName, "firstName cannot be null.");
        Objects.requireNonNull(lastName, "lastName cannot be null.");

        requireNonBlank(firstName, "firstName cannot be blank.");
        requireNonBlank(lastName, "lastName cannot be blank.");

        middleName = (middleName == null || middleName.isBlank()) ? "" : middleName;
    }

    // Static factory methods
    public static FullName of(String firstName, String lastName) {
        return new FullName(firstName, "", lastName);
    }

    public static FullName of(String firstName, String middleName, String lastName) {
        return new FullName(firstName, middleName, lastName);
    }

    // Business methods
    public boolean hasMiddleName() {
        return !middleName.isBlank();
    }

    public String getFullName() {
        StringBuilder stringBuilder = new StringBuilder(firstName).append(" ");
        if (hasMiddleName()) {
            stringBuilder.append(middleName).append(" ");
        }
        stringBuilder.append(lastName);

        return stringBuilder.toString();
    }

    // Overrides
    @Override
    @NonNull
    public String toString() {
        return getFullName();
    }

    // Private helpers
    private static void requireNonBlank(String value, String fieldName) {
        if (value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank.");
        }
    }
}
