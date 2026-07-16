package br.com.usecheck.permissions.core.usecase;

import br.com.usecheck.permissions.core.domain.Permission;
import br.com.usecheck.permissions.core.dto.output.OutputPermissionDTO;
import br.com.usecheck.permissions.core.exception.PermissionNotFoundException;
import br.com.usecheck.permissions.core.gateway.IPermissionGateway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("GetPermissionByIdUseCase Tests")
class GetPermissionByIdUseCaseTest {

    @Mock
    private IPermissionGateway permissionGateway;

    private GetPermissionByIdUseCase useCase;

    private static final Long PERMISSION_ID = 1L;
    private static final String PERMISSION_NAME = "ADMIN";

    @BeforeEach
    void setUp() {
        useCase = new GetPermissionByIdUseCase(permissionGateway);
    }

    @Test
    @DisplayName("Should return permission when found by id")
    void shouldReturnPermissionWhenFoundById() {
        Permission permission = new Permission(PERMISSION_ID, PERMISSION_NAME);
        when(permissionGateway.getPermissionById(PERMISSION_ID)).thenReturn(Optional.of(permission));

        OutputPermissionDTO result = useCase.execute(PERMISSION_ID);

        assertThat(result.id()).isEqualTo(PERMISSION_ID);
        assertThat(result.name()).isEqualTo(PERMISSION_NAME);
    }

    @Test
    @DisplayName("Should throw PermissionNotFoundException when permission not found")
    void shouldThrowWhenPermissionNotFound() {
        when(permissionGateway.getPermissionById(PERMISSION_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(PERMISSION_ID))
                .isInstanceOf(PermissionNotFoundException.class);
    }
}
