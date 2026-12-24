package com.bookreviewhub.backend.domain.account.repositories;

import com.bookreviewhub.backend.domain.account.entities.Account;
import com.bookreviewhub.backend.domain.account.enums.Role;
import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;
import com.bookreviewhub.backend.domain.account.valueobjects.Email;
import com.bookreviewhub.backend.domain.account.valueobjects.Username;

import java.util.Optional;

public interface AccountRepository {

    // Find methods
    Optional<Account> findById(AccountId id);
    Optional<Account> findByUsername(Username username);
    Optional<Account> findByEmail(Email email);
    Optional<Account> findByUsernameOrEmail(Username username, Email email);

    // Existence check methods
    boolean existsById(AccountId id);
    boolean existsByUsername(Username username);
    boolean existsByEmail(Email email);

    // Persistence methods
    Account save(Account account);
    void delete(AccountId id);

    // Aggregate/Statistic methods
    long countByRole(Role role);
}
