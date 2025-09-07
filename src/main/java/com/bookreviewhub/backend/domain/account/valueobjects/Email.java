package com.bookreviewhub.backend.domain.account.valueobjects;

import lombok.NonNull;

import java.io.Serializable;
import java.util.Objects;
import java.util.regex.Pattern;

public record Email(String value) implements Serializable {

    // Regex patterns
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    // Constructors
    public Email {
        Objects.requireNonNull(value, "email cannot be null");
        requireNonBlank(value, "email");

        String trimmedValue = value.trim();
        int atIndex = trimmedValue.indexOf('@');
        if (atIndex < 1 || atIndex == trimmedValue.length() - 1) {
            throw new IllegalArgumentException("Email must contain local part and domain: " + trimmedValue);
        }

        String localPart = trimmedValue.substring(0, atIndex);
        String domainPart = trimmedValue.substring(atIndex + 1).trim().toLowerCase();

        value = localPart + "@" + domainPart;

        requireValidEmailAddress(value);
    }

    // Static factory methods
    public static Email of(String value) {
        return new Email(value);
    }

    // Business methods
    public String domain() {
        int atIndex = value.indexOf('@');
        return value.substring(atIndex + 1);
    }

    public String localPart() {
        int atIndex = value.indexOf('@');
        return value.substring(0, atIndex);
    }

    public boolean isFromDomain(String domain) {
        return this.domain().equalsIgnoreCase(domain);
    }

    // Overrides
    @Override
    @NonNull
    public String toString() {
        return value;
    }

    // Private helpers
    private static void requireNonBlank(String value, String fieldName) {
        if (value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank.");
        }
    }

    private static void requireValidEmailAddress(String value) {
        if (!EMAIL_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("Invalid email address format: " + value);
        }
    }
}
