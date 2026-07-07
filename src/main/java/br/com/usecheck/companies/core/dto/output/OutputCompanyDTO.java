package br.com.usecheck.companies.core.dto.output;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record OutputCompanyDTO(
        @Schema(description = "Company's unique identifier", example = "1")
        Long id,
        @Schema(description = "Organization ID this company belongs to", example = "1")
        Long organization_id,
        @Schema(description = "Company's business name (razão social)", example = "ACME Solutions LTDA")
        String business_name,
        @Schema(description = "Company's trading name (nome fantasia)", example = "ACME")
        String company_name,
        @Schema(description = "Company's CNPJ", example = "12345678000190")
        String cnpj,
        @Schema(description = "Company's status", example = "true")
        boolean active,
        @Schema(description = "Company's creation date", example = "2024-07-06T10:30:00")
        LocalDateTime created_at
) { }
