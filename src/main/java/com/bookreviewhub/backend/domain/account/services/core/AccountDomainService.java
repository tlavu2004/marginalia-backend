package com.bookreviewhub.backend.domain.account.services.core;

import com.bookreviewhub.backend.domain.account.entities.Account;
import com.bookreviewhub.backend.domain.account.enums.Role;
import com.bookreviewhub.backend.domain.account.repositories.AccountRepository;
import com.bookreviewhub.backend.domain.account.services.validators.interfaces.AccountDomainValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountDomainService {

    private final AccountDomainValidator accountDomainValidator;
    private final AccountRepository accountRepository;

    public void activateAccount(Account actor) {
        accountDomainValidator.validateActivationPermission(actor);
        actor.activate();
        accountRepository.save(actor);
    }

    public void deactivateAccount(Account actor) {
        accountDomainValidator.validateDeactivationPermission(actor);
        actor.deactivate();
        accountRepository.save(actor);
    }

    public void banAccount(Account actor, Account target) {
        accountDomainValidator.validateBanPermission(actor, target);
        target.ban();
        accountRepository.save(target);
    }

    public void unbanAccount(Account actor, Account target) {
        accountDomainValidator.validateUnbanPermission(actor, target);
        target.unban();
        accountRepository.save(target);
    }

    public void changeAccountRole(Account actor, Account target, Role newRole) {
        accountDomainValidator.validateRoleChangePermission(actor, target, newRole);
        target.changeRole(newRole);
        accountRepository.save(target);
    }
}
