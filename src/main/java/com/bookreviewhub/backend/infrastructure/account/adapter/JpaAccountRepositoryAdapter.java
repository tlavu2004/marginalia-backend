package com.bookreviewhub.backend.infrastructure.account.adapter;

import com.bookreviewhub.backend.domain.account.entity.Account;
import com.bookreviewhub.backend.domain.account.repository.AccountRepository;
import com.bookreviewhub.backend.domain.account.valueobject.AccountId;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.entity.AccountEntity;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.mapper.AccountJpaMapper;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.repository.JpaAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaAccountRepositoryAdapter implements AccountRepository {

    private final JpaAccountRepository jpaAccountRepository;

    @Override
    public Account save(Account account) {
        AccountEntity savedEntity = jpaAccountRepository.save(AccountJpaMapper.toEntity(account));
        return AccountJpaMapper.toDomain(savedEntity);
    }

//    @Override
//    public Optional<Account> findById(AccountId id) {
//
//    }

    @Override
    public Optional<Account> findByUsername(String username) {
        return jpaAccountRepository.findByUsername(username)
                .map(AccountJpaMapper::toDomain);
    }

//    @Override
//    public Optional<Account> findByEmail(Email email) {
//        return jpaAccountRepository.findByEmail(email)
//                .map(AccountJpaMapper::toDomain);
//    }

//    @Override
//    public Optional<Account> findByUsernameOrEmail(String username, String email) {
//        return jpaAccountRepository.findByUsernameOrEmail(username, email)
//                .map(AccountJpaMapper::toDomain);
//    }

    // TODO: Fix inheritance functions and add combined functions
}
