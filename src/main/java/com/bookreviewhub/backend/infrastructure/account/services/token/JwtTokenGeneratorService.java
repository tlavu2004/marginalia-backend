package com.bookreviewhub.backend.infrastructure.account.services.token;

import com.bookreviewhub.backend.domain.account.services.ports.TokenGeneratorService;
import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.Optional;

public class JwtTokenGeneratorService implements TokenGeneratorService {

    private final Key signingKey;
    private final long accessTokenValidityInMillis;
    private final long refreshTokenValidityInMillis;
    private final String issuer;
    private final String audience;

    public JwtTokenGeneratorService(
            final String secret,
            final long accessTokenValidityInMillis,
            final long refreshTokenValidityInMillis,
            final String issuer,
            final String audience
    ) {
        this.signingKey = Keys.hmacShaKeyFor(secret.getBytes());
        this.accessTokenValidityInMillis = accessTokenValidityInMillis;
        this.refreshTokenValidityInMillis = refreshTokenValidityInMillis;
        this.issuer = issuer;
        this.audience = audience;
    }

    @Override
    public String generateAccessToken(AccountId accountId, Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(accountId.toString())
                .setIssuer(issuer)
                .setAudience(audience)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + accessTokenValidityInMillis))
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }

    @Override
    public String generateRefreshToken(AccountId accountid) {
        return Jwts.builder()
                .setSubject(accountid.toString())
                .setIssuer(issuer)
                .setAudience(audience)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + refreshTokenValidityInMillis))
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }

    @Override
    public boolean isTokenValid(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(signingKey)
                    .build()
                    .parseClaimsJws(token);

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean isTokenExpired(String token) {
        return extractExpiration(token)
                .map(expiration -> expiration.before(new Date()))
                .orElse(true);
    }

    @Override
    public Optional<AccountId> extractAccountId(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(signingKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            String subject = claims.getSubject();
            if (subject == null) {
                return Optional.empty();
            }

            return Optional.of(AccountId.of(Long.parseLong(subject)));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Date> extractExpiration(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(signingKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            return Optional.ofNullable(claims.getExpiration());
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Map<String, Object> extractClaims(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(signingKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            return Map.of();
        }
    }
}
