package br.com.usecheck.companies.core.dto;

import java.time.LocalDateTime;

public record CompanyPersistenceDTO(
        Long id,
        Long organizationId,
        String businessName,
        String companyName,
        String cnpj,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
