package com.bookreviewhub.backend.infrastructure.account.persistence.jpa.repositories;

import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.entities.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataAccountRepository extends JpaRepository<AccountEntity, Long> {

    // Find methods
    Optional<AccountEntity> findByUsername(String username);
    Optional<AccountEntity> findByEmail(String email);
    Optional<AccountEntity> findByUsernameOrEmail(String username, String email);

    // Existence check methods
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

    // Aggregate/Statistic methods
    long countByRole(String role);
}
