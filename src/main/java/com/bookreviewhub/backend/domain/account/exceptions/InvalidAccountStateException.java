package com.bookreviewhub.backend.domain.account.exceptions;

import com.bookreviewhub.backend.shared.exceptions.DomainException;

public class InvalidAccountStateException extends DomainException {
    public InvalidAccountStateException(String message) {
        super(message);
    }
}
