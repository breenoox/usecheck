package br.com.usecheck.users.core.usecase;

import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.dto.input.UpdateUserDTO;
import br.com.usecheck.users.core.dto.output.OutputUserDTO;
import br.com.usecheck.users.core.exception.UserExistByEmailException;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("UpdateUserUseCase Tests")
class UpdateUserUseCaseTest {

    @Mock
    private IUserGateway userGateway;

    private UpdateUserUseCase useCase;

    private static final Long TEST_ID = 1L;
    private static final String TEST_EMAIL = "john@example.com";

    @BeforeEach
    void setUp() {
        useCase = new UpdateUserUseCase(userGateway);
    }

    @Test
    @DisplayName("Should update an existing user")
    void shouldUpdateUserSuccessfully() {
        User existingUser = User.newUser("John", "Doe", TEST_EMAIL, "oldPassword", 1L);
        UpdateUserDTO dto = new UpdateUserDTO("Jane", "Smith", "jane@example.com", "newPassword", false, 2L);

        when(userGateway.findUserById(TEST_ID)).thenReturn(Optional.of(existingUser));
        when(userGateway.existByEmail("jane@example.com")).thenReturn(false);
        when(userGateway.update(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        OutputUserDTO result = useCase.execute(TEST_ID, dto);

        assertThat(result.name()).isEqualTo("Jane");
        assertThat(result.email()).isEqualTo("jane@example.com");
        assertThat(result.active()).isFalse();
        assertThat(result.permission_id()).isEqualTo(2L);
    }

    @Test
    @DisplayName("Should not check email uniqueness when the email is unchanged")
    void shouldSkipEmailCheckWhenEmailUnchanged() {
        User existingUser = User.newUser("John", "Doe", TEST_EMAIL, "oldPassword", 1L);
        UpdateUserDTO dto = new UpdateUserDTO("John", "Doe", TEST_EMAIL, "newPassword", true, 1L);

        when(userGateway.findUserById(TEST_ID)).thenReturn(Optional.of(existingUser));
        when(userGateway.update(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        useCase.execute(TEST_ID, dto);

        verify(userGateway, never()).existByEmail(any());
    }

    @Test
    @DisplayName("Should throw UserNotFoundException when user does not exist")
    void shouldThrowWhenUserNotFound() {
        UpdateUserDTO dto = new UpdateUserDTO("Jane", "Smith", "jane@example.com", "pass", true, 1L);
        when(userGateway.findUserById(TEST_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(TEST_ID, dto))
                .isInstanceOf(UserNotFoundException.class);

        verify(userGateway, never()).update(any());
    }

    @Test
    @DisplayName("Should throw UserExistByEmailException when new email is already taken")
    void shouldThrowWhenNewEmailAlreadyTaken() {
        User existingUser = User.newUser("John", "Doe", TEST_EMAIL, "oldPassword", 1L);
        UpdateUserDTO dto = new UpdateUserDTO("John", "Doe", "taken@example.com", "pass", true, 1L);

        when(userGateway.findUserById(TEST_ID)).thenReturn(Optional.of(existingUser));
        when(userGateway.existByEmail("taken@example.com")).thenReturn(true);

        assertThatThrownBy(() -> useCase.execute(TEST_ID, dto))
                .isInstanceOf(UserExistByEmailException.class);

        verify(userGateway, never()).update(any());
    }
}
