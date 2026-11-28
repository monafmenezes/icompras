package com.icompras.auth.api.dto;

import java.util.List;
import java.util.UUID;

public record ValidateTokenResponse(
        boolean valid,
        UUID userId,
        String email,
        List<String> roles
) {
}
