package com.bookreviewhub.backend.domain.account.services.validators.impl;

import com.bookreviewhub.backend.domain.account.entities.Account;
import com.bookreviewhub.backend.domain.account.enums.Role;
import com.bookreviewhub.backend.domain.account.exceptions.InvalidAccountStateException;
import com.bookreviewhub.backend.domain.account.services.validators.interfaces.AccountPermissionValidator;
import com.bookreviewhub.backend.shared.exceptions.PermissionDeniedException;
import org.springframework.stereotype.Service;

@Service
public class AccountPermissionValidatorImpl implements AccountPermissionValidator {

    @Override
    public void validateActivationPermission(Account actor) {
        if (actor.getStatus().isBanned()) {
            throw new PermissionDeniedException("Banned accounts cannot be activated.");
        }

        if (actor.getStatus().isActive()) {
            throw new InvalidAccountStateException("Target account is already active.");
        }
    }

    @Override
    public void validateDeactivationPermission(Account actor) {
        if (actor.getStatus().isBanned()) {
            throw new PermissionDeniedException("Banned accounts cannot be deactivated.");
        }

        if (actor.getStatus().isInactive()) {
            throw new InvalidAccountStateException("Target account is already inactive.");
        }
    }

    @Override
    public void validateBanPermission(Account actor, Account target) {
        if (!actor.getRole().isAdmin()) {
            throw new PermissionDeniedException("Only admins can ban accounts.");
        }

        if (target.equals(actor)) {
            throw new PermissionDeniedException("Admins cannot ban their own account.");
        }

        if (target.getStatus().isBanned()) {
            throw new InvalidAccountStateException("Target account is already banned.");
        }
    }

    @Override
    public void validateUnbanPermission(Account actor, Account target) {
        if (!actor.getRole().isAdmin()) {
            throw new PermissionDeniedException("Only admins can unban accounts.");
        }

        if (!target.getStatus().isBanned()) {
            throw new InvalidAccountStateException("Target account is not banned.");
        }
    }

    @Override
    public void validateRoleChangePermission(Account actor, Account target, Role newRole) {
        if (!actor.getRole().isAdmin()) {
            throw new PermissionDeniedException("Only admins can change roles.");
        }

        if (target.equals(actor)) {
            throw new PermissionDeniedException("Admins cannot change their own role.");
        }

        if (target.getRole().isAdmin() && !newRole.isAdmin()) {
            throw new PermissionDeniedException("Admin role can only be changed by another admin.");
        }
    }
}
