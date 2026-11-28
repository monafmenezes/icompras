package com.icompras.auth.service;

import com.icompras.auth.api.dto.LoginRequest;
import com.icompras.auth.api.dto.LoginResponse;
import com.icompras.auth.api.dto.MeResponse;
import com.icompras.auth.api.dto.RegisterRequest;
import com.icompras.auth.api.dto.UserResponse;
import com.icompras.auth.api.dto.ValidateTokenResponse;
import com.icompras.auth.api.mapper.UserMapper;
import com.icompras.auth.config.JwtProperties;
import com.icompras.auth.domain.Role;
import com.icompras.auth.domain.User;
import com.icompras.auth.repository.UserRepository;
import com.icompras.auth.service.exception.ConflictException;
import com.icompras.auth.service.exception.ForbiddenException;
import com.icompras.auth.service.exception.NotFoundException;
import com.icompras.auth.service.exception.UnauthorizedException;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final JwtService jwtService;
    private final JwtProperties jwtProperties;

    @Transactional
    public UserResponse register(RegisterRequest request) {
        String email = normalizeEmail(request.email());
        if (userRepository.existsByEmail(email)) {
            throw new ConflictException("Email already registered");
        }

        User user = new User();
        user.setName(request.name().trim());
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setRole(Role.CUSTOMER);
        user.setActive(true);
        User created = userRepository.save(user);
        return userMapper.toResponse(created);
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(normalizeEmail(request.email()))
                .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));
        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid credentials");
        }
        if (!user.isActive()) {
            throw new ForbiddenException("User is inactive");
        }
        return new LoginResponse(
                jwtService.generateAccessToken(user),
                "Bearer",
                jwtProperties.expirationSeconds(),
                null
        );
    }

    @Transactional(readOnly = true)
    public MeResponse me(Authentication authentication) {
        Jwt jwt = (Jwt) authentication.getPrincipal();
        UUID userId = UUID.fromString(jwt.getSubject());
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Authenticated user not found"));
        return new MeResponse(user.getId(), user.getName(), user.getEmail(), List.of(user.getRole().name()));
    }

    @Transactional(readOnly = true)
    public ValidateTokenResponse validate(Authentication authentication) {
        Jwt jwt = (Jwt) authentication.getPrincipal();
        return new ValidateTokenResponse(
                true,
                UUID.fromString(jwt.getSubject()),
                jwt.getClaimAsString("email"),
                jwt.getClaimAsStringList("roles")
        );
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
