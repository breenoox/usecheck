package br.com.usecheck.users.core.usecase;

import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.exception.UserNotFoundException;
import br.com.usecheck.users.core.gateway.IUserGateway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("DeleteUserUseCase Tests")
class DeleteUserUseCaseTest {

    @Mock
    private IUserGateway userGateway;

    private DeleteUserUseCase useCase;

    private static final Long TEST_ID = 1L;

    @BeforeEach
    void setUp() {
        useCase = new DeleteUserUseCase(userGateway);
    }

    @Test
    @DisplayName("Should delete the user when it exists")
    void shouldDeleteUserById() {
        User user = User.newUser("John", "Doe", "john@example.com", "pass", 1L);
        when(userGateway.findUserById(TEST_ID)).thenReturn(Optional.of(user));

        useCase.execute(TEST_ID);

        verify(userGateway).deleteById(TEST_ID);
    }

    @Test
    @DisplayName("Should throw UserNotFoundException and not delete when user does not exist")
    void shouldThrowWhenUserNotFound() {
        when(userGateway.findUserById(TEST_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(TEST_ID))
                .isInstanceOf(UserNotFoundException.class);

        verify(userGateway, never()).deleteById(any());
    }
}
