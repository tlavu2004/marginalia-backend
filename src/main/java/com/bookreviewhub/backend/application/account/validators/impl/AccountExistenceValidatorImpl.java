package com.bookreviewhub.backend.application.account.validators.impl;

import com.bookreviewhub.backend.domain.account.repositories.AccountRepository;
import com.bookreviewhub.backend.domain.account.services.validators.interfaces.AccountExistenceValidator;
import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;
import com.bookreviewhub.backend.domain.account.valueobjects.Email;
import com.bookreviewhub.backend.domain.account.valueobjects.Username;
import com.bookreviewhub.backend.shared.exceptions.DuplicateResourceException;
import com.bookreviewhub.backend.shared.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountExistenceValidatorImpl implements AccountExistenceValidator {

    private final AccountRepository accountRepository;

    @Override
    public void validateAccountExists(AccountId accountId) {
        if (!accountRepository.existsById(accountId)) {
            throw new ResourceNotFoundException(
                    String.format("Account with ID %s was not found.", accountId.value())
            );
        }
    }

    @Override
    public void validateUsernameUniqueness(Username username) {
        if (accountRepository.existsByUsername(username)) {
            throw new DuplicateResourceException(
                    String.format("Username %s is already taken.", username.value())
            );
        }
    }

    @Override
    public void validateEmailUniqueness(Email email) {
        if (accountRepository.existsByEmail(email)) {
            throw new DuplicateResourceException(
                    String.format("Email %s is already taken.", email.value())
            );
        }
    }
}
