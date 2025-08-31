package com.bookreviewhub.backend.domain.account.entity;

import com.bookreviewhub.backend.domain.account.enums.Provider;
import com.bookreviewhub.backend.domain.account.enums.Role;
import com.bookreviewhub.backend.domain.account.enums.Status;
import lombok.Getter;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = "hashedPassword")
public class Account {
    private Long id;
    private String username;
    private String hashedPassword;
    private String email;
    private Role role;
    private String firstName;
    private String middleName;
    private String lastName;
    private Provider provider;
    private String providerId;
    private LocalDateTime createdAt;
    private LocalDateTime lastLoginAt;
    private LocalDateTime updatedAt;
    private Status status;
    private LocalDateTime bannedAt;
    private LocalDateTime deactivatedAt;
}
