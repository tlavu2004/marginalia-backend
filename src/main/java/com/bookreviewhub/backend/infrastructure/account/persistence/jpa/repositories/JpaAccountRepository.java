package com.bookreviewhub.backend.infrastructure.account.persistence.jpa.repositories;

import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.entities.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaAccountRepository extends JpaRepository<AccountEntity, Long> {
    Optional<AccountEntity> findByUsername(String username);
    Optional<AccountEntity> findByEmail(String email);
    Optional<AccountEntity> findByUsernameOrEmail(String username, String email);
}
