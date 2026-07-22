package br.com.usecheck.usersAuth.core.dto;

import jakarta.validation.constraints.NotBlank;

public record ChangePasswordRequest(
        @NotBlank String newPassword
) { }
