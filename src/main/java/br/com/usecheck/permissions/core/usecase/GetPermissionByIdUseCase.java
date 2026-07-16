package br.com.usecheck.permissions.core.usecase;

import br.com.usecheck.permissions.core.domain.Permission;
import br.com.usecheck.permissions.core.dto.output.OutputPermissionDTO;
import br.com.usecheck.permissions.core.exception.PermissionNotFoundException;
import br.com.usecheck.permissions.core.gateway.IPermissionGateway;

public class GetPermissionByIdUseCase {

    private final IPermissionGateway permissionGateway;

    public GetPermissionByIdUseCase(IPermissionGateway permissionGateway) {
        this.permissionGateway = permissionGateway;
    }

    public OutputPermissionDTO execute(Long id) {
        return permissionGateway.getPermissionById(id)
                .map(Permission::toOutput)
                .orElseThrow(() -> new PermissionNotFoundException(id));
    }
}
