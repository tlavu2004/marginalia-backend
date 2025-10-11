package com.bookreviewhub.backend.infrastructure.account.adapters;

import com.bookreviewhub.backend.domain.account.entities.Account;
import com.bookreviewhub.backend.domain.account.enums.Role;
import com.bookreviewhub.backend.domain.account.repositories.AccountRepository;
import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;
import com.bookreviewhub.backend.domain.account.valueobjects.Email;
import com.bookreviewhub.backend.domain.account.valueobjects.Username;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.entities.AccountEntity;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.mappers.AccountJpaMapper;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.repositories.SpringDataAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaAccountRepositoryAdapter implements AccountRepository {

    private final SpringDataAccountRepository springDataAccountRepository;

    // Find methods
    @Override
    public Optional<Account> findById(AccountId id) {
        return springDataAccountRepository.findById(id.value())
                .map(AccountJpaMapper::toDomain);
    }

    @Override
    public Optional<Account> findByUsername(Username username) {
        return springDataAccountRepository.findByUsername(username.value())
                .map(AccountJpaMapper::toDomain);
    }

    @Override
    public Optional<Account> findByEmail(Email email) {
        return springDataAccountRepository.findByEmail(email.value())
                .map(AccountJpaMapper::toDomain);
    }

    @Override
    public Optional<Account> findByUsernameOrEmail(Username username, Email email) {
        return springDataAccountRepository.findByUsernameOrEmail(username.value(), email.value())
                .map(AccountJpaMapper::toDomain);
    }

    // Existence check methods
    @Override
    public boolean existsById(AccountId accountId) {
        return springDataAccountRepository.existsById(accountId.value());
    }

    @Override
    public boolean existsByUsername(Username username) {
        return springDataAccountRepository.existsByUsername(username.value());
    }

    @Override
    public boolean existsByEmail(Email email) {
        return springDataAccountRepository.existsByEmail(email.value());
    }

    // Persistence methods
    @Override
    public Account save(Account account) {
        AccountEntity savedEntity = springDataAccountRepository.save(AccountJpaMapper.toEntity(account));
        return AccountJpaMapper.toDomain(savedEntity);
    }

    @Override
    public void delete(AccountId id) {
        springDataAccountRepository.deleteById(id.value());
    }

    // Aggregate/Statistic methods
    @Override
    public long countByRole(Role role) {
        return springDataAccountRepository.countByRole(role.name());
    }
}
