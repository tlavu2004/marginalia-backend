package com.bookreviewhub.backend.shared.exceptions;

public class PermissionDeniedException extends DomainException {
    public PermissionDeniedException(String message) {
        super(message);
    }
}
