package com.bookreviewhub.backend.domain.account.exceptions;

import com.bookreviewhub.backend.domain.account.valueobjects.Username;

public class UsernameAlreadyTakenException extends RuntimeException {

    public UsernameAlreadyTakenException(Username username) {
        super("Username already taken: " + username.toString());
    }
}
