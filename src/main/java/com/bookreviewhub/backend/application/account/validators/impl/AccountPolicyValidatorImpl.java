package com.bookreviewhub.backend.application.account.validators.impl;

import com.bookreviewhub.backend.domain.account.entities.Account;
import com.bookreviewhub.backend.domain.account.enums.Role;
import com.bookreviewhub.backend.domain.account.repositories.AccountRepository;
import com.bookreviewhub.backend.domain.account.services.validators.interfaces.AccountPolicyValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountPolicyValidatorImpl implements AccountPolicyValidator {

    private final AccountRepository accountRepository;

    // @Override
    // public void validateAccountDeletionPolicy(Account account) {}
    //
    // @Override
    // public void validateAgeRequirement(Account account) {}

    public void validateNotLastAdmin(Account actor) {
        if (actor.getRole().isAdmin()) {
            long adminCount = accountRepository.countByRole(Role.ADMIN);
            if (adminCount <= 1 && !actor.getRole().isAdmin()) {
                throw new IllegalStateException("Cannot perform this action. At least one admin must remain.");
            }
        }
    }

    public void validateNotLastModerator(Account actor) {
        if (actor.getRole().isModerator()) {
            long moderatorCount = accountRepository.countByRole(Role.MODERATOR);
            if (moderatorCount <= 1 && !actor.getRole().isModerator()) {
                throw new IllegalStateException("Cannot perform this action. At least one moderator must remain.");
            }
        }
    }
}
