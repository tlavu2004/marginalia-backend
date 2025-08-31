package com.bookreviewhub.backend.domain.account.repository;

import com.bookreviewhub.backend.domain.account.entity.Account;

import java.util.Optional;

public interface AccountRepository {
    Account save(Account account);
    Optional<Account> findByUsername(String username);
    Optional<Account> findByEmail(String email);
    Optional<Account> findByUsernameOrEmail(String username, String email);
}
