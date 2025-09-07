package com.bookreviewhub.backend.domain.account.valueobjects.authproviders;

import com.bookreviewhub.backend.domain.account.enums.Provider;

import java.util.Optional;

public record LocalAuthProvider() implements AuthProvider {

    @Override
    public Provider getAuthProvider() {
        return Provider.LOCAL;
    }

    @Override
    public Optional<String> getAuthProviderId() {
        return Optional.empty();
    }
}
