package br.com.usecheck.permissions.core.domain;

import br.com.usecheck.permissions.core.dto.output.OutputPermissionDTO;

public class Permission {
    private Long id;
    private String name;

    public OutputPermissionDTO toOutput() {
        return new OutputPermissionDTO(
                this.id,
                this.name
        );
    }
}
