package com.bookreviewhub.backend.infrastructure.account.services.password;

import com.bookreviewhub.backend.domain.account.services.ports.PasswordEncryptionService;
import com.bookreviewhub.backend.domain.account.valueobjects.Password;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class BCryptPasswordEncryptionService implements PasswordEncryptionService {

    private final PasswordEncoder passwordEncoder;

    public BCryptPasswordEncryptionService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Password hash(String rawPassword) {
        String hashedValue = passwordEncoder.encode(rawPassword);
        return Password.fromHashed(hashedValue);
    }

    @Override
    public boolean matches(String rawPassword, Password hashedPassword) {
        return passwordEncoder.matches(rawPassword, hashedPassword.hashedValue());
    }
}
