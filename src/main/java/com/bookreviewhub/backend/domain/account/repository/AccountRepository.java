package com.bookreviewhub.backend.domain.account.repository;

import com.bookreviewhub.backend.domain.account.entity.Account;
import com.bookreviewhub.backend.domain.account.valueobject.AccountId;
import com.bookreviewhub.backend.domain.account.valueobject.Email;

import java.util.Optional;

public interface AccountRepository {
    Optional<Account> findById(AccountId id);
    Optional<Account> findByUsername(String username);
    Optional<Account> findByEmail(Email email);
    Account save(Account account);
    void delete(AccountId id);
}
