package com.bookreviewhub.backend.domain.account.services.validators.interfaces;

import com.bookreviewhub.backend.domain.account.entities.Account;

public interface AccountPolicyValidator {
    // void validateAccountDeletionPolicy(Account account);
    // void validateAgeRequirement(Account account);

    void validateNotLastAdmin(Account actor);
    void validateNotLastModerator(Account actor);
}
