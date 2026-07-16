package br.com.usecheck.users.core.dto;

import java.time.LocalDateTime;

public record UserPersistenceDTO(
        Long id,
        String name,
        String surname,
        String email,
        String password,
        boolean active,
        Long permissionId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
