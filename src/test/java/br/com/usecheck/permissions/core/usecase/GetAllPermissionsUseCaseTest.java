package br.com.usecheck.permissions.core.usecase;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.permissions.core.domain.Permission;
import br.com.usecheck.permissions.core.dto.output.OutputPermissionDTO;
import br.com.usecheck.permissions.core.gateway.IPermissionGateway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("GetAllPermissionsUseCase Tests")
class GetAllPermissionsUseCaseTest {

    @Mock
    private IPermissionGateway permissionGateway;

    private GetAllPermissionsUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new GetAllPermissionsUseCase(permissionGateway);
    }

    @Test
    @DisplayName("Should return all permissions with pagination metadata")
    void shouldReturnAllPermissionsWithPagination() {
        Permission permission1 = new Permission(1L, "ADMIN");
        Permission permission2 = new Permission(2L, "USER");
        PaginatedResponseDTO<Permission> gatewayResponse = new PaginatedResponseDTO<>(
                List.of(permission1, permission2), 2, 1, 0, 2
        );
        when(permissionGateway.getPermissions(0, 2)).thenReturn(gatewayResponse);

        PaginatedResponseDTO<OutputPermissionDTO> result = useCase.execute();

        assertThat(result.items()).hasSize(2);
        assertThat(result.items().get(0).name()).isEqualTo("ADMIN");
        assertThat(result.items().get(1).name()).isEqualTo("USER");
        assertThat(result.totalItems()).isEqualTo(2);
    }

    @Test
    @DisplayName("Should always request the first page with a fixed page size")
    void shouldRequestFixedPagination() {
        PaginatedResponseDTO<Permission> gatewayResponse = new PaginatedResponseDTO<>(List.of(), 0, 0, 0, 2);
        when(permissionGateway.getPermissions(0, 2)).thenReturn(gatewayResponse);

        useCase.execute();

        verify(permissionGateway).getPermissions(0, 2);
    }

    @Test
    @DisplayName("Should return an empty list when there are no permissions")
    void shouldReturnEmptyListWhenNoPermissionsExist() {
        PaginatedResponseDTO<Permission> gatewayResponse = new PaginatedResponseDTO<>(List.of(), 0, 0, 0, 2);
        when(permissionGateway.getPermissions(0, 2)).thenReturn(gatewayResponse);

        PaginatedResponseDTO<OutputPermissionDTO> result = useCase.execute();

        assertThat(result.items()).isEmpty();
    }
}
