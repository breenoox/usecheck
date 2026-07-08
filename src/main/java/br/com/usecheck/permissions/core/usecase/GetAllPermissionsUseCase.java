package br.com.usecheck.permissions.core.usecase;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.permissions.core.domain.Permission;
import br.com.usecheck.permissions.core.dto.output.OutputPermissionDTO;
import br.com.usecheck.permissions.core.gateway.IPermissionGateway;

public class GetAllPermissionsUseCase {

    private final IPermissionGateway permissionGateway;

    public GetAllPermissionsUseCase(IPermissionGateway permissionGateway) {
        this.permissionGateway = permissionGateway;
    }

    public PaginatedResponseDTO<OutputPermissionDTO> getAllPermissions() {
        PaginatedResponseDTO<Permission> permissions = permissionGateway.getPermissions(0, 2);

        var permissionsOutput = permissions.items().stream()
                .map(Permission::toOutput)
                .toList();

        return new PaginatedResponseDTO<>(
                permissionsOutput,
                permissions.totalItems(),
                permissions.totalPages(),
                permissions.currentPage(),
                permissions.pageSize()
        );
    }
}
