package br.com.usecheck.organizations.core.dto.input;

import io.swagger.v3.oas.annotations.media.Schema;

public record UpdateOrganizationDTO(
        @Schema(description = "Organization's name", example = "ACME Corporation")
        String name,
        @Schema(description = "Organization's status", example = "true")
        boolean active
) { }
