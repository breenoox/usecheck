package br.com.usecheck.organizations.core.dto;

import java.time.LocalDateTime;

public record OrganizationPersistenceDTO(
        Long id,
        String name,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
