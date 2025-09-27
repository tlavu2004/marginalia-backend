package com.bookreviewhub.backend.application.account.service;

import com.bookreviewhub.backend.domain.account.entity.Account;
import com.bookreviewhub.backend.domain.account.repositories.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public void ensureAccountDoesNotExist(String username, String email) {

        if (accountRepository.findByUsername(username).isPresent()) {
            throw new IllegalArgumentException("Username is already taken");
        }
        if (accountRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email is already registered");
        }
    }

    public Account save(Account account) {

        return accountRepository.save(account);
    }
}
