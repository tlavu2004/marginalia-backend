package com.bookreviewhub.backend.domain.account.services.validators.interfaces;

import com.bookreviewhub.backend.domain.account.entities.Account;
import com.bookreviewhub.backend.domain.account.enums.Role;

public interface AccountPermissionValidator {

    void validateActivationPermission(Account actor, Account target);
    void validateDeactivationPermission(Account actor, Account target);
    void validateBanPermission(Account actor, Account target);
    void validateUnbanPermission(Account actor, Account target);
    void validateRoleChangePermission(Account actor, Account target, Role role);
}
