package br.com.usecheck.users.core.dto.output;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record OutputUserDTO(
                @Schema(description = "User's unique identifier", example = "1")
                Long id,
                @Schema(description = "User's first name", example = "João")
                String name,
                @Schema(description = "User's last name", example = "Silva")
                String surname,
                @Schema(description = "User's email address", example = "joao@example.com")
                String email,
                @Schema(description = "User's status", example = "true")
                boolean active,
                @Schema(description = "Permission ID associated with user", example = "1")
                Long permission_id,
                @Schema(description = "User's creation date", example = "2024-07-06T10:30:00")
                LocalDateTime created_at
) { }
