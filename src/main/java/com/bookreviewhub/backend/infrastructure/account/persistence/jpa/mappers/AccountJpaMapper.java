package com.bookreviewhub.backend.infrastructure.account.persistence.jpa.mappers;

import com.bookreviewhub.backend.domain.account.entities.Account;
import com.bookreviewhub.backend.domain.account.enums.Role;
import com.bookreviewhub.backend.domain.account.enums.Status;
import com.bookreviewhub.backend.domain.account.factories.AuthProviderFactory;
import com.bookreviewhub.backend.domain.account.valueobjects.*;
import com.bookreviewhub.backend.domain.account.valueobjects.authproviders.AuthProvider;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.entities.AccountEntity;

public class AccountJpaMapper {

    // Entity -> Domain
    public static Account toDomain(AccountEntity entity) {
        if (entity == null) return null;

        FullName fullName = new FullName(
                entity.getFirstName(),
                entity.getMiddleName(),
                entity.getLastName()
        );

        AuthProvider authProvider = AuthProviderFactory.fromEntity(
                entity.getProvider(),
                entity.getProviderId()
        );

        return Account.reconstruct(
                new AccountId(entity.getId()),
                new Username(entity.getUsername()),
                new Password(entity.getHashedPassword()),
                new Email(entity.getEmail()),
                entity.getRole(),
                fullName,
                authProvider,
                entity.getCreatedAt(),
                entity.getLastLoginAt(),
                entity.getUpdatedAt(),
                entity.getStatus()
        );
    }

    // Domain -> Entity
    public static AccountEntity toEntity(Account domain) {
        if (domain == null) return null;

        return AccountEntity.builder()
                .id(domain.getId() != null ? domain.getId().value() : null)
                .username(domain.getUsername().value())
                .hashedPassword(domain.getPassword().hashedValue())
                .email(domain.getEmail().value())
                .role(domain.getRole() != null ? domain.getRole() : Role.USER)
                .firstName(domain.getFullName().firstName())
                .middleName(domain.getFullName().middleName())
                .lastName(domain.getFullName().lastName())
                .provider(domain.getAuthProvider().getAuthProvider())
                .providerId(domain.getAuthProvider().getAuthProviderId().orElse(null))
                .createdAt(domain.getCreatedAt())
                .lastLoginAt(domain.getLastLoginAt())
                .updatedAt(domain.getUpdatedAt())
                .status(domain.getStatus() != null ? domain.getStatus() : Status.ACTIVE)
                .build();
    }
}
