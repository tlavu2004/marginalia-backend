package com.bookreviewhub.backend.domain.account.services.validators.interfaces;

import com.bookreviewhub.backend.domain.account.entities.Account;
import com.bookreviewhub.backend.domain.account.enums.Role;

public interface AccountPermissionValidator {

    void validateActivationPermission(Account actor);
    void validateDeactivationPermission(Account actor);
    void validateBanPermission(Account actor, Account target);
    void validateUnbanPermission(Account actor, Account target);
    void validateRoleChangePermission(Account actor, Account target, Role role);
}
