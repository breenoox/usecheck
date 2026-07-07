package br.com.usecheck.organizations.infra;

import java.time.LocalDateTime;

public record OrganizationPersistenceDTO(
        Long id,
        String name,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
