package com.bookreviewhub.backend.infrastructure.account.adapters;

import com.bookreviewhub.backend.domain.account.entities.Account;
import com.bookreviewhub.backend.domain.account.repositories.AccountRepository;
import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;
import com.bookreviewhub.backend.domain.account.valueobjects.Email;
import com.bookreviewhub.backend.domain.account.valueobjects.Username;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.entities.AccountEntity;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.mappers.AccountJpaMapper;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.repositories.JpaAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaAccountRepositoryAdapter implements AccountRepository {

    private final JpaAccountRepository jpaAccountRepository;

    @Override
    public Optional<Account> findById(AccountId id) {
        return jpaAccountRepository.findById(id.value())
                .map(AccountJpaMapper::toDomain);
    }

    @Override
    public Optional<Account> findByUsername(String username) {
        return jpaAccountRepository.findByUsername(username)
                .map(AccountJpaMapper::toDomain);
    }

    @Override
    public Optional<Account> findByEmail(Email email) {
        return jpaAccountRepository.findByEmail(email.value())
                .map(AccountJpaMapper::toDomain);
    }

    @Override
    public Optional<Account> findByUsernameOrEmail(Username username, Email email) {
        return jpaAccountRepository.findByUsernameOrEmail(username.value(), email.value())
                .map(AccountJpaMapper::toDomain);
    }

    @Override
    public Account save(Account account) {
        AccountEntity savedEntity = jpaAccountRepository.save(AccountJpaMapper.toEntity(account));
        return AccountJpaMapper.toDomain(savedEntity);
    }

    @Override
    public void delete(AccountId id) {
        jpaAccountRepository.deleteById(id.value());
    }
}
