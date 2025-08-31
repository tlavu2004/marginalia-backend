package com.bookreviewhub.backend.infrastructure;

import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.entity.AccountEntity;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.repository.JpaAccountRepository;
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
    private final JpaAccountRepository jpaAccountRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        AccountEntity accountEntity = jpaAccountRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        return org.springframework.security.core.userdetails.User
                .withUsername(accountEntity.getUsername())
                .password(accountEntity.getHashedPassword())
                .authorities(Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + accountEntity.getRole().name())))
                .build();
    }
}
