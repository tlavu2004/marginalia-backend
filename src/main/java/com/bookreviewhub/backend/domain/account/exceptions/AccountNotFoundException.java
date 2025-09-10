package com.bookreviewhub.backend.domain.account.exceptions;

public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(String identifier) {

        super("Account not found with identifier: " + identifier);
    }
}
