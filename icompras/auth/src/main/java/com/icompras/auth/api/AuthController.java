package com.icompras.auth.api;

import com.icompras.auth.api.dto.LoginRequest;
import com.icompras.auth.api.dto.LoginResponse;
import com.icompras.auth.api.dto.MeResponse;
import com.icompras.auth.api.dto.RegisterRequest;
import com.icompras.auth.api.dto.UserResponse;
import com.icompras.auth.api.dto.ValidateTokenResponse;
import com.icompras.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/refresh")
    public ResponseEntity<Void> refresh() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    @GetMapping("/me")
    public MeResponse me(Authentication authentication) {
        return authService.me(authentication);
    }

    @PostMapping("/validate")
    public ValidateTokenResponse validate(Authentication authentication) {
        return authService.validate(authentication);
    }
}
