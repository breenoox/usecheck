package br.com.usecheck.usersAuth.core.dto;

public record LoginResponse(
        String token,
        long tokenExpiresIn
) { }