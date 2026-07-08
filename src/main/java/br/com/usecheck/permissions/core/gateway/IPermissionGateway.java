package br.com.usecheck.permissions.core.gateway;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.permissions.core.domain.Permission;

import java.util.Optional;

public interface IPermissionGateway {
    Optional<Permission> getPermissionById(Long id);
    PaginatedResponseDTO<Permission> getPermissions(int page, int limit);
}
