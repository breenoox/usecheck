package br.com.usecheck.organizations.core.dto.output;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record OutputOrganizationDTO(
        @Schema(description = "Organization's unique identifier", example = "1")
        Long id,
        @Schema(description = "Organization's name", example = "ACME Corporation")
        String name,
        @Schema(description = "Organization's status", example = "true")
        boolean active,
        @Schema(description = "Organization's creation date", example = "2024-07-06T10:30:00")
        LocalDateTime created_at
) { }
