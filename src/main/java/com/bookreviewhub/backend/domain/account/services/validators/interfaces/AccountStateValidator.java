package com.bookreviewhub.backend.domain.account.services.validators.interfaces;

import com.bookreviewhub.backend.domain.account.entities.Account;

// Unimplemented interface
public interface AccountStateValidator {
    void validateAccountIsActive(Account account);
    void validateAccountIsNotBanned(Account account);
    void validateAccountIsVerified(Account account);
}
