package br.com.usecheck.permissions.infra.gateway;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.permissions.core.domain.Permission;
import br.com.usecheck.permissions.core.gateway.IPermissionGateway;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class PermissionGatewayImp implements IPermissionGateway {

    @Override
    public Optional<Permission> getPermissionById(Long id) {

        return Optional.empty();
    }

    @Override
    public PaginatedResponseDTO<Permission> getPermissions(int page, int limit) {
        return null;
    }
}
