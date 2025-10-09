package com.bookreviewhub.backend.domain.account.services.validators.interfaces;

import com.bookreviewhub.backend.domain.account.entities.Account;

// Unimplemented interface
public interface AccountPolicyValidator {
    void validateAccountDeletionPolicy(Account account);
    void validateAgeRequirement(Account account);
}
