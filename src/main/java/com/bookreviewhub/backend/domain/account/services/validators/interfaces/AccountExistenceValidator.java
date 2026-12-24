package com.bookreviewhub.backend.domain.account.services.validators.interfaces;

import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;
import com.bookreviewhub.backend.domain.account.valueobjects.Email;
import com.bookreviewhub.backend.domain.account.valueobjects.Username;

public interface AccountExistenceValidator {

    void validateAccountExists(AccountId accountId);
    void validateUsernameUniqueness(Username username);
    void validateEmailUniqueness(Email email);
}
