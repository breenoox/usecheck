package br.com.usecheck.companies.core.dto.input;

import io.swagger.v3.oas.annotations.media.Schema;

public record UpdateCompanyDTO(
        @Schema(description = "Company's business name (razão social)", example = "ACME Solutions LTDA")
        String businessName,
        @Schema(description = "Company's trading name (nome fantasia)", example = "ACME")
        String companyName,
        @Schema(description = "Company's CNPJ", example = "12345678000190")
        String cnpj,
        @Schema(description = "Company's status", example = "true")
        boolean active
) { }
