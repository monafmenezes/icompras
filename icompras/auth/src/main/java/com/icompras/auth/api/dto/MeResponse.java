package com.icompras.auth.api.dto;

import java.util.List;
import java.util.UUID;

public record MeResponse(
        UUID id,
        String name,
        String email,
        List<String> roles
) {
}
