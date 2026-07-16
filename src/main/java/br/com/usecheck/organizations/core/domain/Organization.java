package br.com.usecheck.organizations.core.domain;

import br.com.usecheck.organizations.core.dto.output.OutputOrganizationDTO;
import br.com.usecheck.organizations.core.dto.OrganizationPersistenceDTO;

import java.time.LocalDateTime;
import java.util.Objects;

public class Organization {
    private Long id;
    private String name;
    private boolean active;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

    private Organization(
            Long id,
            String name,
            boolean active,
            LocalDateTime created_at,
            LocalDateTime updated_at
    ) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.active = active;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    public static Organization newOrganization(
            String name
    ) {
        return new Organization(
                null,
                name,
                true,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

    public void updateOrganization(
            String name,
            boolean active
    ) {
        this.name = name;
        this.active = active;
        this.updated_at = LocalDateTime.now();
    }

    public OutputOrganizationDTO toOutput() {
        return new OutputOrganizationDTO(
                this.id,
                this.name,
                this.active,
                this.created_at
        );
    }

    public OrganizationPersistenceDTO toPersistence() {
        return new OrganizationPersistenceDTO(
                this.id,
                this.name,
                this.active,
                this.created_at,
                this.updated_at
        );
    }

    public static Organization toRestore(
            Long id,
            String name,
            boolean active,
            LocalDateTime created_at,
            LocalDateTime updated_at
    ) {
        return new Organization(
                id,
                name,
                active,
                created_at,
                updated_at
        );
    }
}
