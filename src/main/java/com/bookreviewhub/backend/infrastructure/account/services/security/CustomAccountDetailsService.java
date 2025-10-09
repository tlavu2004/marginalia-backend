package com.bookreviewhub.backend.infrastructure.account.services.security;

import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.entities.AccountEntity;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.repositories.SpringDataAccountRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomAccountDetailsService implements UserDetailsService {
    private final SpringDataAccountRepository springDataAccountRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        AccountEntity accountEntity = springDataAccountRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        return org.springframework.security.core.userdetails.User
                .withUsername(accountEntity.getUsername())
                .password(accountEntity.getHashedPassword())
                .authorities(Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + accountEntity.getRole().name())))
                .build();
    }
}
