package com.bookreviewhub.backend.domain.account.services.validators.interfaces;

public interface AccountDomainValidator
        extends AccountExistenceValidator,
        AccountPermissionValidator,
        AccountStateValidator,
        AccountRoleValidator,
        AccountPolicyValidator {
}
