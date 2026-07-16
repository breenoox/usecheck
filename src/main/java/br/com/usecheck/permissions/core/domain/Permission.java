package br.com.usecheck.permissions.core.domain;

import br.com.usecheck.permissions.core.dto.output.OutputPermissionDTO;
import br.com.usecheck.permissions.core.dto.output.PermissionPersistenceDTO;

public class Permission {
    private Long id;
    private String name;

    public Permission(
            Long id,
            String name
    ) {
        this.id = id;
        this.name = name;
    }

    public OutputPermissionDTO toOutput() {
        return new OutputPermissionDTO(
                this.id,
                this.name
        );
    }

    public static Permission toRestore(
            Long id,
            String name
    ) {
        return new Permission(
                id,
                name
        );
    }

    public PermissionPersistenceDTO toPersistence() {
        return new PermissionPersistenceDTO(
                this.id,
                this.name
        );
    }
}
