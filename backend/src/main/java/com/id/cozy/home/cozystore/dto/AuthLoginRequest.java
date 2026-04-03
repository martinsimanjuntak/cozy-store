package com.id.cozy.home.cozystore.dto;

import jakarta.validation.constraints.NotBlank;

public record AuthLoginRequest(
        @NotBlank(message = "username wajib diisi")
        String username,
        @NotBlank(message = "password wajib diisi")
        String password
) {
}
