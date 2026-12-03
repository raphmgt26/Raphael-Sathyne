package com.basespringboot.dto;

public record LoginResponse(
        String accessToken,
        String tokenType
) {
}