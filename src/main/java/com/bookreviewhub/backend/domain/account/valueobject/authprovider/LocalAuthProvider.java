package com.bookreviewhub.backend.domain.account.valueobject.authprovider;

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
