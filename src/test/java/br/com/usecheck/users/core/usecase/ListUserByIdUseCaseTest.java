package br.com.usecheck.users.core.usecase;

import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.dto.output.OutputUserDTO;
import br.com.usecheck.users.core.exception.UserNotFoundException;
import br.com.usecheck.users.core.gateway.IUserGateway;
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
@DisplayName("ListUserByIdUseCase Tests")
class ListUserByIdUseCaseTest {

    @Mock
    private IUserGateway userGateway;

    private ListUserByIdUseCase useCase;

    private static final Long TEST_ID = 1L;

    @BeforeEach
    void setUp() {
        useCase = new ListUserByIdUseCase(userGateway);
    }

    @Test
    @DisplayName("Should return the user when it exists")
    void shouldReturnUserWhenFound() {
        User user = User.newUser("John", "Doe", "john@example.com", "pass", 1L);
        when(userGateway.findUserById(TEST_ID)).thenReturn(Optional.of(user));

        OutputUserDTO result = useCase.execute(TEST_ID);

        assertThat(result.name()).isEqualTo("John");
        assertThat(result.email()).isEqualTo("john@example.com");
    }

    @Test
    @DisplayName("Should throw UserNotFoundException when user does not exist")
    void shouldThrowWhenUserNotFound() {
        when(userGateway.findUserById(TEST_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(TEST_ID))
                .isInstanceOf(UserNotFoundException.class);
    }
}
