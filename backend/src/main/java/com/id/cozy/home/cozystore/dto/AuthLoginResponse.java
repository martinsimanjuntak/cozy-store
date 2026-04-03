package com.id.cozy.home.cozystore.dto;

public record AuthLoginResponse(
        String token,
        String tokenType,
        String username,
        String fullName,
        String role
) {
}
