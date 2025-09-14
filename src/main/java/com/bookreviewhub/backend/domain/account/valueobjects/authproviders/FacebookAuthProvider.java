package com.bookreviewhub.backend.domain.account.valueobjects.authproviders;

import com.bookreviewhub.backend.domain.account.enums.Provider;

import java.util.Optional;

public record FacebookAuthProvider(String providerId) implements AuthProvider {

    @Override
    public Provider getAuthProvider() {
        return Provider.FACEBOOK;
    }

    @Override
    public java.util.Optional<String> getAuthProviderId() {
        return Optional.of(providerId);
    }
}
