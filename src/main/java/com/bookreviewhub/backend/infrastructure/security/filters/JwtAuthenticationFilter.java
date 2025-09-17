package com.bookreviewhub.backend.infrastructure.security.filters;

import com.bookreviewhub.backend.domain.account.services.ports.TokenGeneratorService;
import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final TokenGeneratorService tokenGeneratorService;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest httpServletRequest,
            @NonNull HttpServletResponse httpServletResponse,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        final String authHeader = httpServletRequest.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(httpServletRequest, httpServletResponse);
            return;
        }

        final String token = authHeader.substring(7);

        // Extract AccountId from token
        Optional<AccountId> accountIdOptional = tokenGeneratorService.extractAccountId(token);
        if (accountIdOptional.isEmpty()) {
            writeUnauthorizedResponse(httpServletResponse, "Invalid JWT token");
            return;
        }

        // Check if user is already authenticated
        if (SecurityContextHolder.getContext().getAuthentication() != null) {
            filterChain.doFilter(httpServletRequest, httpServletResponse);
            return;
        }

        // Validate token
        if ((!tokenGeneratorService.isTokenValid(token) || tokenGeneratorService.isTokenExpired(token))) {
            writeUnauthorizedResponse(httpServletResponse, "Invalid or expired JWT token");
            return;
        }

        // Load user details and set authentication
        UserDetails userDetails = userDetailsService.loadUserByUsername(accountIdOptional.get().toString());
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                userDetails.getAuthorities()
        );
        SecurityContextHolder.getContext().setAuthentication(authToken);

        filterChain.doFilter(httpServletRequest, httpServletResponse);
    }

    private void writeUnauthorizedResponse(HttpServletResponse response, String message) throws IOException {
        if (!response.isCommitted()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"" + message + "\"}");
        }
    }
}
