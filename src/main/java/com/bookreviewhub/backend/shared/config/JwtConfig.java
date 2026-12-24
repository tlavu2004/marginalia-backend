package com.bookreviewhub.backend.shared.config;

import com.bookreviewhub.backend.domain.account.services.ports.TokenGeneratorService;
import com.bookreviewhub.backend.infrastructure.account.services.token.JwtTokenGeneratorService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JwtConfig {

    @Bean
    public TokenGeneratorService tokenGeneratorService(JwtProperties jwtProperties) {
        return new JwtTokenGeneratorService(
                jwtProperties.getSecret(),
                jwtProperties.getAccessTokenTtl(),
                jwtProperties.getRefreshTokenTtl(),
                jwtProperties.getIssuer(),
                jwtProperties.getAudience()
        );
    }
}
