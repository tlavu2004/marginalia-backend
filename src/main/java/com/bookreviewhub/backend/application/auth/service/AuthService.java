package com.bookreviewhub.backend.application.auth.service;

import com.bookreviewhub.backend.application.account.service.AccountService;
import com.bookreviewhub.backend.application.auth.dto.request.RegisterRequest;
import com.bookreviewhub.backend.application.auth.dto.request.LoginRequest;
import com.bookreviewhub.backend.application.auth.dto.response.AuthResponse;
import com.bookreviewhub.backend.domain.account.entity.Account;
import com.bookreviewhub.backend.domain.account.enums.Provider;
import com.bookreviewhub.backend.domain.account.enums.Role;
import com.bookreviewhub.backend.domain.account.enums.Status;
import com.bookreviewhub.backend.infrastructure.security.jwt.JwtService;
import com.bookreviewhub.backend.shared.constant.SuccessCode;
import lombok.extern.slf4j.Slf4j;
import com.bookreviewhub.backend.shared.dto.response.SuccessResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    // private final JpaAccountRepository jpaAccountRepository;
    private final AccountService accountService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public SuccessResponse<Void> register(RegisterRequest registerRequest, String path) {
        accountService.ensureAccountDoesNotExist(
                registerRequest.getUsername(),
                registerRequest.getEmail()
        );

        // TODO: Validate avatar URL if necessary

        Account account = Account.builder()
                .username(registerRequest.getUsername())
                .hashedPassword(passwordEncoder.encode(registerRequest.getPassword()))
                .email(registerRequest.getEmail())
                .role(Role.USER)
                .firstName(registerRequest.getFirstName())
                .middleName(registerRequest.getMiddleName())
                .lastName(registerRequest.getLastName())
                .provider(Provider.LOCAL)
                //.avatarId(registerRequest.getAvatarId())
                .createdAt(LocalDateTime.now())
                .status(Status.ACTIVE)
                .build();

        Account savedAccount = accountService.save(account);

        log.info("New user registered with ID: {}", savedAccount.getId());

        return SuccessResponse.created(SuccessCode.REGISTER_SUCCESS, path,null);
    }

    public SuccessResponse<AuthResponse> login(LoginRequest loginRequest, String path) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtService.generateToken(loginRequest.getUsername());

        AuthResponse authResponse = AuthResponse.builder()
                .accessToken(jwt)
                .build();

        return SuccessResponse.ok(SuccessCode.LOGIN_SUCCESS, path, authResponse);
    }
}
