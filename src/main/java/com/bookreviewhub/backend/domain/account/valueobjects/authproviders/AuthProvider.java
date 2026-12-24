package com.bookreviewhub.backend.domain.account.valueobjects.authproviders;

import com.bookreviewhub.backend.domain.account.enums.Provider;

import java.util.Optional;

public sealed interface AuthProvider
        permits LocalAuthProvider,
                GoogleAuthProvider,
                FacebookAuthProvider {

    Provider getAuthProvider();
    Optional<String> getAuthProviderId();

    default boolean isLocal() {
        return getAuthProvider() == Provider.LOCAL;
    }
}
