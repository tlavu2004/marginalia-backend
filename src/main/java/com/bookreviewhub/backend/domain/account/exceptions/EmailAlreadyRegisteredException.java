package com.bookreviewhub.backend.domain.account.exceptions;

import com.bookreviewhub.backend.domain.account.valueobjects.Email;

public class EmailAlreadyRegisteredException extends RuntimeException {

    public EmailAlreadyRegisteredException(Email email) {
        super("Email already registered: " + email.toString());
    }
}
