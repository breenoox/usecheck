package br.com.usecheck.users.core.domain;

import br.com.usecheck.users.core.dto.UserPersistenceDTO;
import br.com.usecheck.users.core.dto.output.OutputUserDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("User Domain Tests")
class UserTest {

    private static final String TEST_NAME = "John";
    private static final String TEST_SURNAME = "Doe";
    private static final String TEST_EMAIL = "john@example.com";
    private static final String TEST_PASSWORD = "password123";
    private static final Long TEST_PERMISSION_ID = 1L;

    @Nested
    @DisplayName("newUser")
    class NewUser {

        @Test
        @DisplayName("Should create a new active user with valid data")
        void shouldCreateNewUserWithValidData() {
            User user = User.newUser(TEST_NAME, TEST_SURNAME, TEST_EMAIL, TEST_PASSWORD, TEST_PERMISSION_ID);

            assertThat(user.getId()).isNull();
            assertThat(user.getName()).isEqualTo(TEST_NAME);
            assertThat(user.getSurname()).isEqualTo(TEST_SURNAME);
            assertThat(user.getEmail()).isEqualTo(TEST_EMAIL);
            assertThat(user.getPassword()).isEqualTo(TEST_PASSWORD);
            assertThat(user.isActive()).isTrue();
            assertThat(user.getPermissionId()).isEqualTo(TEST_PERMISSION_ID);
        }

        @Test
        @DisplayName("Should throw NullPointerException when name is null")
        void shouldThrowWhenNameIsNull() {
            assertThatThrownBy(() -> User.newUser(null, TEST_SURNAME, TEST_EMAIL, TEST_PASSWORD, TEST_PERMISSION_ID))
                    .isInstanceOf(NullPointerException.class)
                    .hasMessageContaining("Name cannot be null");
        }

        @Test
        @DisplayName("Should throw NullPointerException when surname is null")
        void shouldThrowWhenSurnameIsNull() {
            assertThatThrownBy(() -> User.newUser(TEST_NAME, null, TEST_EMAIL, TEST_PASSWORD, TEST_PERMISSION_ID))
                    .isInstanceOf(NullPointerException.class)
                    .hasMessageContaining("Surname cannot be null");
        }

        @Test
        @DisplayName("Should throw NullPointerException when email is null")
        void shouldThrowWhenEmailIsNull() {
            assertThatThrownBy(() -> User.newUser(TEST_NAME, TEST_SURNAME, null, TEST_PASSWORD, TEST_PERMISSION_ID))
                    .isInstanceOf(NullPointerException.class)
                    .hasMessageContaining("Email cannot be null");
        }

        @Test
        @DisplayName("Should throw NullPointerException when password is null")
        void shouldThrowWhenPasswordIsNull() {
            assertThatThrownBy(() -> User.newUser(TEST_NAME, TEST_SURNAME, TEST_EMAIL, null, TEST_PERMISSION_ID))
                    .isInstanceOf(NullPointerException.class)
                    .hasMessageContaining("Password cannot be null");
        }
    }

    @Nested
    @DisplayName("updateUser")
    class UpdateUser {

        @Test
        @DisplayName("Should update all mutable fields")
        void shouldUpdateUserData() {
            User user = User.newUser(TEST_NAME, TEST_SURNAME, TEST_EMAIL, TEST_PASSWORD, TEST_PERMISSION_ID);

            user.updateUser("Jane", "Smith", "jane@example.com", "newPassword123", false, 2L);

            assertThat(user.getName()).isEqualTo("Jane");
            assertThat(user.getSurname()).isEqualTo("Smith");
            assertThat(user.getEmail()).isEqualTo("jane@example.com");
            assertThat(user.getPassword()).isEqualTo("newPassword123");
            assertThat(user.isActive()).isFalse();
            assertThat(user.getPermissionId()).isEqualTo(2L);
        }
    }

    @Nested
    @DisplayName("hasDifferentEmail")
    class HasDifferentEmail {

        @Test
        @DisplayName("Should return true when comparing a different email")
        void shouldReturnTrueForDifferentEmail() {
            User user = User.newUser(TEST_NAME, TEST_SURNAME, TEST_EMAIL, TEST_PASSWORD, TEST_PERMISSION_ID);

            assertThat(user.hasDifferentEmail("other@example.com")).isTrue();
        }

        @Test
        @DisplayName("Should return false when comparing the same email")
        void shouldReturnFalseForSameEmail() {
            User user = User.newUser(TEST_NAME, TEST_SURNAME, TEST_EMAIL, TEST_PASSWORD, TEST_PERMISSION_ID);

            assertThat(user.hasDifferentEmail(TEST_EMAIL)).isFalse();
        }
    }

    @Nested
    @DisplayName("toRestore")
    class ToRestore {

        @Test
        @DisplayName("Should restore a user preserving id and timestamps")
        void shouldRestoreUserFromPersistenceData() {
            LocalDateTime now = LocalDateTime.now();
            Long userId = 999L;

            User user = User.toRestore(
                    userId, TEST_NAME, TEST_SURNAME, TEST_EMAIL, TEST_PASSWORD, false, TEST_PERMISSION_ID, now, now
            );

            assertThat(user.getId()).isEqualTo(userId);
            assertThat(user.isActive()).isFalse();
        }
    }

    @Nested
    @DisplayName("conversions")
    class Conversions {

        @Test
        @DisplayName("Should convert user to output DTO without exposing password")
        void shouldConvertUserToOutputDTO() {
            User user = User.newUser(TEST_NAME, TEST_SURNAME, TEST_EMAIL, TEST_PASSWORD, TEST_PERMISSION_ID);

            OutputUserDTO output = user.toOutput();

            assertThat(output.name()).isEqualTo(TEST_NAME);
            assertThat(output.surname()).isEqualTo(TEST_SURNAME);
            assertThat(output.email()).isEqualTo(TEST_EMAIL);
            assertThat(output.active()).isTrue();
            assertThat(output.permission_id()).isEqualTo(TEST_PERMISSION_ID);
            assertThat(output.created_at()).isNotNull();
        }

        @Test
        @DisplayName("Should convert user to persistence DTO")
        void shouldConvertUserToPersistenceDTO() {
            User user = User.newUser(TEST_NAME, TEST_SURNAME, TEST_EMAIL, TEST_PASSWORD, TEST_PERMISSION_ID);

            UserPersistenceDTO persistence = user.toPersistence();

            assertThat(persistence.name()).isEqualTo(TEST_NAME);
            assertThat(persistence.password()).isEqualTo(TEST_PASSWORD);
            assertThat(persistence.permissionId()).isEqualTo(TEST_PERMISSION_ID);
        }
    }
}
