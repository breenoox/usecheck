package br.com.usecheck.users.core.dto.input;

import io.swagger.v3.oas.annotations.media.Schema;

public record CreateUserDTO(
        @Schema(description = "User's first name", example = "João")
        String name,
        
        @Schema(description = "User's last name", example = "Silva")
        String surname,

        @Schema(description = "User's email address", example = "joao@example.com")
        String email,

        @Schema(description = "User's password", example = "SecurePassword123!")
        String password,

        @Schema(description = "User's status", example = "true")
        boolean active,

        @Schema(description = "Permission ID associated with user", example = "1")
        Long permissionId
) { }
