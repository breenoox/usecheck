package br.com.usecheck.permissions.infra.mapper;

import br.com.usecheck.permissions.core.domain.Permission;
import br.com.usecheck.permissions.core.dto.output.PermissionPersistenceDTO;
import br.com.usecheck.permissions.infra.entity.PermissionEntity;

public class PermissionMapper {

    public static Permission toDomain(PermissionEntity entity) {
        return Permission.toRestore(
                entity.getId(),
                entity.getName()
        );
    }

    public static PermissionEntity toEntity(Permission permission) {
        PermissionPersistenceDTO dto = permission.toPersistence();

        return new PermissionEntity(
                dto.id(),
                dto.name()
        );
    }
}
