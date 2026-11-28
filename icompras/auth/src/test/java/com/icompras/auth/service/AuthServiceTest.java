package com.icompras.auth.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import com.icompras.auth.api.dto.LoginRequest;
import com.icompras.auth.api.dto.RegisterRequest;
import com.icompras.auth.api.mapper.UserMapper;
import com.icompras.auth.config.JwtProperties;
import com.icompras.auth.domain.User;
import com.icompras.auth.repository.UserRepository;
import com.icompras.auth.service.exception.ConflictException;
import com.icompras.auth.service.exception.UnauthorizedException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private UserMapper userMapper;
    @Mock
    private JwtService jwtService;

    private final JwtProperties jwtProperties = new JwtProperties("issuer", "secret", 3600, 604800);

    private AuthService authService;

    @Test
    void shouldRejectDuplicateEmail() {
        authService = new AuthService(userRepository, passwordEncoder, userMapper, jwtService, jwtProperties);
        RegisterRequest request = new RegisterRequest("Maria", "maria@email.com", "Senha@123");
        when(userRepository.existsByEmail("maria@email.com")).thenReturn(true);

        assertThatThrownBy(() -> authService.register(request))
                .isInstanceOf(ConflictException.class);
    }

    @Test
    void shouldRejectInvalidCredentials() {
        authService = new AuthService(userRepository, passwordEncoder, userMapper, jwtService, jwtProperties);
        LoginRequest request = new LoginRequest("maria@email.com", "Senha@123");
        User user = new User();
        user.setEmail("maria@email.com");
        user.setPasswordHash("hash");
        user.setActive(true);

        when(userRepository.findByEmail("maria@email.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(request.password(), user.getPasswordHash())).thenReturn(false);
        assertThatThrownBy(() -> authService.login(request))
                .isInstanceOf(UnauthorizedException.class);
    }
}
