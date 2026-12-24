package com.bookreviewhub.backend.domain.account.factories;

import com.bookreviewhub.backend.domain.account.enums.Provider;
import com.bookreviewhub.backend.domain.account.valueobjects.authproviders.AuthProvider;
import com.bookreviewhub.backend.domain.account.valueobjects.authproviders.FacebookAuthProvider;
import com.bookreviewhub.backend.domain.account.valueobjects.authproviders.GoogleAuthProvider;
import com.bookreviewhub.backend.domain.account.valueobjects.authproviders.LocalAuthProvider;

public final class AuthProviderFactory {

    private  AuthProviderFactory() {}

    public static AuthProvider fromEntity(Provider provider, String providerId) {
        return switch (provider) {
            case LOCAL -> new LocalAuthProvider();
            case GOOGLE -> new GoogleAuthProvider(providerId);
            case FACEBOOK -> new FacebookAuthProvider(providerId);
        };

    }
}
