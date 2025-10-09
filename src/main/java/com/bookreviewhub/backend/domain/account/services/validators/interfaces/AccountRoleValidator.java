package com.bookreviewhub.backend.domain.account.services.validators.interfaces;

import com.bookreviewhub.backend.domain.account.entities.Account;
import com.bookreviewhub.backend.domain.account.enums.Role;

// Unimplemented interface
public interface AccountRoleValidator {
    void validateRoleChangePermission(Account actor, Account target, Role newRole);
    void validateAdminRoleDowngrade(Account actor);
}
