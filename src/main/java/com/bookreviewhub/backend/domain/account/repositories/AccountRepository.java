package com.bookreviewhub.backend.domain.account.repositories;

import com.bookreviewhub.backend.domain.account.entities.Account;
import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;
import com.bookreviewhub.backend.domain.account.valueobjects.Email;
import com.bookreviewhub.backend.domain.account.valueobjects.Username;

import java.util.Optional;

public interface AccountRepository {
    Optional<Account> findById(AccountId id);
    Optional<Account> findByUsername(String username);
    Optional<Account> findByEmail(Email email);
    Optional<Account> findByUsernameOrEmail(Username username, Email email);
    Account save(Account account);
    void delete(AccountId id);
}
