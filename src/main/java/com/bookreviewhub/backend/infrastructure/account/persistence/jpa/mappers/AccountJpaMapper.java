package com.bookreviewhub.backend.infrastructure.account.persistence.jpa.mappers;

import com.bookreviewhub.backend.domain.account.entities.Account;
import com.bookreviewhub.backend.infrastructure.account.persistence.jpa.entities.AccountEntity;

public class AccountJpaMapper {

    public static Account toDomain(AccountEntity entity) {
        if (entity == null) return null;

        return Account.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .hashedPassword(entity.getHashedPassword())
                .email(entity.getEmail())
                .role(entity.getRole())
                .firstName(entity.getFirstName())
                .middleName(entity.getMiddleName())
                .lastName(entity.getLastName())
                .provider(entity.getProvider())
                .providerId(entity.getProviderId())
                .createdAt(entity.getCreatedAt())
                .lastLoginAt(entity.getLastLoginAt())
                .updatedAt(entity.getUpdatedAt())
                .status(entity.getStatus())
                .bannedAt(entity.getBannedAt())
                .deactivatedAt(entity.getDeactivatedAt())
                .build();
    }

    public static AccountEntity toEntity(Account domain) {
        if (domain == null) return null;

        return AccountEntity.builder()
                .id(domain.getId())
                .username(domain.getUsername())
                .hashedPassword(domain.getHashedPassword())
                .email(domain.getEmail())
                .role(domain.getRole())
                .firstName(domain.getFirstName())
                .middleName(domain.getMiddleName())
                .lastName(domain.getLastName())
                .provider(domain.getProvider())
                .providerId(domain.getProviderId())
                .createdAt(domain.getCreatedAt())
                .lastLoginAt(domain.getLastLoginAt())
                .updatedAt(domain.getUpdatedAt())
                .status(domain.getStatus())
                .bannedAt(domain.getBannedAt())
                .deactivatedAt(domain.getDeactivatedAt())
                .build();
    }
}
