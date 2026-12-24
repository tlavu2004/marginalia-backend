package com.bookreviewhub.backend.domain.account.services.ports;

import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;

import java.util.Date;
import java.util.Map;
import java.util.Optional;

public interface TokenGeneratorService {

    // --- Generation ---
    String generateAccessToken(AccountId accountId, Map<String, Object> claims);
    String generateRefreshToken(AccountId accountId);

    // --- Validation ---
    boolean isTokenValid(String token);
    boolean isTokenExpired(String token);

    // --- Extraction ---
    Optional<AccountId> extractAccountId(String token);
    Map<String, Object> extractClaims(String token);
    Optional<Date> extractExpiration(String token);
}
