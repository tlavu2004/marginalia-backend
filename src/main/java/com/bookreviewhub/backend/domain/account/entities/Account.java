package com.bookreviewhub.backend.domain.account.entities;

import com.bookreviewhub.backend.domain.account.enums.Role;
import com.bookreviewhub.backend.domain.account.enums.Status;
import com.bookreviewhub.backend.domain.account.valueobjects.*;
import com.bookreviewhub.backend.domain.account.valueobjects.authproviders.AuthProvider;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = "password")
public class Account {

    @EqualsAndHashCode.Include
    private final AccountId id;

    private Username username;
    private Password password;
    private Email email;
    private Role role;
    private FullName fullName;
    private final AuthProvider authProvider;
    private final LocalDateTime createdAt;
    private LocalDateTime lastLoginAt;
    private LocalDateTime updatedAt;
    private Status status;

    private Account (
            AccountId id,
            Username username,
            Password password,
            Email email,
            Role role,
            FullName fullName,
            AuthProvider authProvider,
            LocalDateTime createdAt,
            Status status
    ) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
        this.fullName = fullName;
        this.authProvider = authProvider;
        this.createdAt = createdAt;
        this.status = status;
    }

    public static Account createNew (
            Username username,
            Password password,
            Email email,
            Role role,
            FullName fullName,
            AuthProvider authProvider
    ) {

        Objects.requireNonNull(role, "role cannot be null.");
        Objects.requireNonNull(fullName, "fullName cannot be null.");
        Objects.requireNonNull(authProvider, "authProvider cannot be null.");

        if (authProvider.isLocal() && password.isBlank()) {
            throw new IllegalArgumentException("password is required for local authProvider.");
        }

        return new Account(
                null,
                username,
                password,
                email,
                role,
                fullName,
                authProvider,
                LocalDateTime.now(),
                Status.ACTIVE
        );
    }

    public static Account reconstruct(
            AccountId id,
            Username username,
            Password password,
            Email email,
            Role role,
            FullName fullName,
            AuthProvider authProvider,
            LocalDateTime createdAt,
            LocalDateTime lastLoginAt,
            LocalDateTime updatedAt,
            Status status
    ) {
        Account account = new Account(
                id,
                username,
                password,
                email,
                role,
                fullName,
                authProvider,
                createdAt,
                status
        );
        account.lastLoginAt = lastLoginAt;
        account.updatedAt = updatedAt;

        return account;
    }

    public void updateLoginTimestamp() {
        this.lastLoginAt = LocalDateTime.now();
    }

    public void activate() {
        if (this.status == Status.ACTIVE) {
            throw new IllegalStateException("Account is already active.");
        }

        this.status = Status.ACTIVE;
        this.updatedAt = LocalDateTime.now();
    }

    public void deactivate() {
        if (this.status == Status.INACTIVE) {
            throw new IllegalStateException("Account is already inactive.");
        }

        this.status = Status.INACTIVE;
        this.updatedAt = LocalDateTime.now();
    }

    public void ban() {
        if (this.status == Status.BANNED) {
            throw new IllegalStateException("Account is already banned.");
        }

        this.status = Status.BANNED;
        this.updatedAt = LocalDateTime.now();
    }

    public void unban() {
        if (this.status == Status.ACTIVE || this.status == Status.INACTIVE) {
            throw new IllegalStateException("Account is already unbanned.");
        }

        this.status = Status.ACTIVE;
        this.updatedAt = LocalDateTime.now();
    }

    public void changeUsername(Username newUsername) {
        Objects.requireNonNull(newUsername, "new username cannot be null.");
        this.username = newUsername;
        this.updatedAt = LocalDateTime.now();
    }

    public void changePassword(Password newPassword) {
        Objects.requireNonNull(newPassword, "newPassword cannot be null.");

        if (this.authProvider.isLocal()) {
            this.password = newPassword;
            this.updatedAt = LocalDateTime.now();
        } else {
            throw new UnsupportedOperationException("Cannot change password for non-local authProvider.");
        }
    }

    public void changeFullName(FullName newFullName) {
        Objects.requireNonNull(newFullName, "newFullName cannot be null.");
        this.fullName = newFullName;
        this.updatedAt = LocalDateTime.now();
    }

    public void changeEmail(Email newEmail) {
        Objects.requireNonNull(newEmail, "newEmail cannot be null.");
        this.email = newEmail;
        this.updatedAt = LocalDateTime.now();
    }

    public void changeRole(Role newRole) {
        Objects.requireNonNull(newRole, "newRole cannot be null.");
        this.role = newRole;
        this.updatedAt = LocalDateTime.now();
    }
}
