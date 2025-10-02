package com.bookreviewhub.backend.domain.account.services.ports;

import com.bookreviewhub.backend.domain.account.valueobjects.Password;

public interface PasswordEncryptionService {

    Password hash(String rawPassword);
    boolean matches(String rawPassword, Password hashedPassword);
}
