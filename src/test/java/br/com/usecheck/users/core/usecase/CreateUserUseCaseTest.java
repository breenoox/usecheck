package br.com.usecheck.users.core.usecase;

import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.dto.input.CreateUserDTO;
import br.com.usecheck.users.core.dto.output.OutputUserDTO;
import br.com.usecheck.users.core.exception.UserExistByEmailException;
import br.com.usecheck.users.core.gateway.IUserGateway;
import br.com.usecheck.usersAuth.core.gateway.IEncryptPassword;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CreateUserUseCase Tests")
class CreateUserUseCaseTest {

    @Mock
    private IUserGateway userGateway;
    private IEncryptPassword encryptPassword;

    private CreateUserUseCase useCase;

    private static final String TEST_NAME = "John";
    private static final String TEST_SURNAME = "Doe";
    private static final String TEST_EMAIL = "john@example.com";
    private static final String TEST_PASSWORD = "password123";
    private static final Long TEST_PERMISSION_ID = 1L;

    private final CreateUserDTO dto = new CreateUserDTO(
            TEST_NAME, TEST_SURNAME, TEST_EMAIL, TEST_PASSWORD, true, TEST_PERMISSION_ID
    );

    @BeforeEach
    void setUp() {
        useCase = new CreateUserUseCase(userGateway, encryptPassword);
    }

    @Test
    @DisplayName("Should create user successfully when email is not taken")
    void shouldCreateUserSuccessfullyWithValidData() {
        User savedUser = User.newUser(TEST_NAME, TEST_SURNAME, TEST_EMAIL, TEST_PASSWORD, TEST_PERMISSION_ID);
        when(userGateway.existByEmail(TEST_EMAIL)).thenReturn(false);
        when(userGateway.save(any(User.class))).thenReturn(savedUser);

        OutputUserDTO result = useCase.execute(dto);

        assertThat(result.name()).isEqualTo(TEST_NAME);
        assertThat(result.surname()).isEqualTo(TEST_SURNAME);
        assertThat(result.email()).isEqualTo(TEST_EMAIL);
        assertThat(result.active()).isTrue();
        assertThat(result.permission_id()).isEqualTo(TEST_PERMISSION_ID);
    }

    @Test
    @DisplayName("Should throw UserExistByEmailException when email already exists")
    void shouldThrowWhenEmailAlreadyExists() {
        when(userGateway.existByEmail(TEST_EMAIL)).thenReturn(true);

        assertThatThrownBy(() -> useCase.execute(dto))
                .isInstanceOf(UserExistByEmailException.class)
                .hasMessageContaining(TEST_EMAIL);

        verify(userGateway, never()).save(any());
    }

    @Test
    @DisplayName("Should check email uniqueness before saving")
    void shouldCallGatewayInCorrectOrder() {
        User savedUser = User.newUser(TEST_NAME, TEST_SURNAME, TEST_EMAIL, TEST_PASSWORD, TEST_PERMISSION_ID);
        when(userGateway.existByEmail(TEST_EMAIL)).thenReturn(false);
        when(userGateway.save(any(User.class))).thenReturn(savedUser);

        useCase.execute(dto);

        InOrder inOrder = inOrder(userGateway);
        inOrder.verify(userGateway).existByEmail(TEST_EMAIL);
        inOrder.verify(userGateway).save(any(User.class));
    }
}
