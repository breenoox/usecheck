package br.com.usecheck.users.core.usecase;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.dto.output.OutputUserDTO;
import br.com.usecheck.users.core.gateway.IUserGateway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ListUsersUseCase Tests")
class ListUsersUseCaseTest {

    @Mock
    private IUserGateway userGateway;

    private ListUsersUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new ListUsersUseCase(userGateway);
    }

    @Test
    @DisplayName("Should map paginated users to output DTOs preserving pagination metadata")
    void shouldReturnPaginatedUsers() {
        User user1 = User.newUser("John", "Doe", "john@example.com", "pass", 1L);
        User user2 = User.newUser("Jane", "Smith", "jane@example.com", "pass", 1L);
        PaginatedResponseDTO<User> gatewayResponse = new PaginatedResponseDTO<>(
                List.of(user1, user2), 2, 1, 0, 10
        );
        when(userGateway.findAllUsers(0, 10)).thenReturn(gatewayResponse);

        PaginatedResponseDTO<OutputUserDTO> result = useCase.execute(0, 10);

        assertThat(result.items()).hasSize(2);
        assertThat(result.items().get(0).name()).isEqualTo("John");
        assertThat(result.totalItems()).isEqualTo(2);
    }

    @Test
    @DisplayName("Should return an empty list when there are no users")
    void shouldReturnEmptyListWhenNoUsersExist() {
        PaginatedResponseDTO<User> gatewayResponse = new PaginatedResponseDTO<>(List.of(), 0, 0, 0, 10);
        when(userGateway.findAllUsers(0, 10)).thenReturn(gatewayResponse);

        PaginatedResponseDTO<OutputUserDTO> result = useCase.execute(0, 10);

        assertThat(result.items()).isEmpty();
        assertThat(result.totalItems()).isZero();
    }
}
