package br.com.usecheck.permissions.core.domain;

import br.com.usecheck.permissions.core.dto.output.OutputPermissionDTO;
import br.com.usecheck.permissions.core.dto.output.PermissionPersistenceDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Permission Domain Tests")
class PermissionTest {

    private static final Long TEST_ID = 1L;
    private static final String TEST_NAME = "ADMIN";

    @Test
    @DisplayName("Should create a permission with valid data")
    void shouldCreatePermissionWithValidData() {
        Permission permission = new Permission(TEST_ID, TEST_NAME);

        assertNotNull(permission);
        OutputPermissionDTO output = permission.toOutput();
        assertEquals(TEST_ID, output.id());
        assertEquals(TEST_NAME, output.name());
    }

    @Test
    @DisplayName("Should create permission with null ID")
    void shouldCreatePermissionWithNullId() {
        Permission permission = new Permission(null, TEST_NAME);

        assertNotNull(permission);
        OutputPermissionDTO output = permission.toOutput();
        assertNull(output.id());
        assertEquals(TEST_NAME, output.name());
    }

    @Test
    @DisplayName("Should create permission with null name")
    void shouldCreatePermissionWithNullName() {
        Permission permission = new Permission(TEST_ID, null);

        assertNotNull(permission);
        OutputPermissionDTO output = permission.toOutput();
        assertEquals(TEST_ID, output.id());
        assertNull(output.name());
    }

    @Test
    @DisplayName("Should restore permission from data")
    void shouldRestorePermissionFromData() {
        Permission permission = Permission.toRestore(TEST_ID, TEST_NAME);

        assertNotNull(permission);
        OutputPermissionDTO output = permission.toOutput();
        assertEquals(TEST_ID, output.id());
        assertEquals(TEST_NAME, output.name());
    }

    @Test
    @DisplayName("Should convert permission to output DTO")
    void shouldConvertPermissionToOutputDTO() {
        Permission permission = new Permission(TEST_ID, TEST_NAME);

        OutputPermissionDTO output = permission.toOutput();

        assertNotNull(output);
        assertEquals(TEST_ID, output.id());
        assertEquals(TEST_NAME, output.name());
    }

    @Test
    @DisplayName("Should convert permission to persistence DTO")
    void shouldConvertPermissionToPersistenceDTO() {
        Permission permission = new Permission(TEST_ID, TEST_NAME);

        PermissionPersistenceDTO persistence = permission.toPersistence();

        assertNotNull(persistence);
        assertEquals(TEST_ID, persistence.id());
        assertEquals(TEST_NAME, persistence.name());
    }

    @Test
    @DisplayName("Should create multiple permissions with different data")
    void shouldCreateMultiplePermissionsWithDifferentData() {
        Permission permission1 = new Permission(1L, "ADMIN");
        Permission permission2 = new Permission(2L, "USER");
        Permission permission3 = new Permission(3L, "VIEWER");

        OutputPermissionDTO output1 = permission1.toOutput();
        OutputPermissionDTO output2 = permission2.toOutput();
        OutputPermissionDTO output3 = permission3.toOutput();

        assertNotEquals(output1.id(), output2.id());
        assertNotEquals(output2.id(), output3.id());
        assertNotEquals(output1.name(), output2.name());
        assertNotEquals(output2.name(), output3.name());
    }

    @Test
    @DisplayName("Should handle permission name with spaces")
    void shouldHandlePermissionNameWithSpaces() {
        String nameWithSpaces = "ADMIN FULL ACCESS";
        Permission permission = new Permission(TEST_ID, nameWithSpaces);

        OutputPermissionDTO output = permission.toOutput();
        assertEquals(nameWithSpaces, output.name());
    }

    @Test
    @DisplayName("Should handle permission name with special characters")
    void shouldHandlePermissionNameWithSpecialCharacters() {
        String nameWithSpecialChars = "ADMIN_READ_WRITE.v1";
        Permission permission = new Permission(TEST_ID, nameWithSpecialChars);

        OutputPermissionDTO output = permission.toOutput();
        assertEquals(nameWithSpecialChars, output.name());
    }

    @Test
    @DisplayName("Should handle empty string as permission name")
    void shouldHandleEmptyStringAsPermissionName() {
        Permission permission = new Permission(TEST_ID, "");

        OutputPermissionDTO output = permission.toOutput();
        assertEquals("", output.name());
    }

    @Test
    @DisplayName("Should handle very long permission name")
    void shouldHandleVeryLongPermissionName() {
        String longName = "A".repeat(500);
        Permission permission = new Permission(TEST_ID, longName);

        OutputPermissionDTO output = permission.toOutput();
        assertEquals(longName, output.name());
    }

    @Test
    @DisplayName("Should maintain permission name case")
    void shouldMaintainPermissionNameCase() {
        String mixedCaseName = "AdMiN_uSeR_ViEwEr";
        Permission permission = new Permission(TEST_ID, mixedCaseName);

        OutputPermissionDTO output = permission.toOutput();
        assertEquals(mixedCaseName, output.name());
    }

    @Test
    @DisplayName("Should handle negative ID")
    void shouldHandleNegativeId() {
        Permission permission = new Permission(-1L, TEST_NAME);

        OutputPermissionDTO output = permission.toOutput();
        assertEquals(-1L, output.id());
    }

    @Test
    @DisplayName("Should handle zero as ID")
    void shouldHandleZeroAsId() {
        Permission permission = new Permission(0L, TEST_NAME);

        OutputPermissionDTO output = permission.toOutput();
        assertEquals(0L, output.id());
    }

    @Test
    @DisplayName("Should preserve ID when restoring")
    void shouldPreserveIdWhenRestoring() {
        Long permissionId = 9999L;
        Permission permission = Permission.toRestore(permissionId, TEST_NAME);

        PermissionPersistenceDTO persistence = permission.toPersistence();
        assertEquals(permissionId, persistence.id());
    }

    @Test
    @DisplayName("Should handle permission with unicode characters")
    void shouldHandlePermissionWithUnicodeCharacters() {
        String unicodeName = "ADMIN_权限_permiso";
        Permission permission = new Permission(TEST_ID, unicodeName);

        OutputPermissionDTO output = permission.toOutput();
        assertEquals(unicodeName, output.name());
    }

    @Test
    @DisplayName("Should create permission with same ID but different name")
    void shouldCreatePermissionWithSameIdButDifferentName() {
        Permission permission1 = new Permission(1L, "ADMIN");
        Permission permission2 = new Permission(1L, "USER");

        OutputPermissionDTO output1 = permission1.toOutput();
        OutputPermissionDTO output2 = permission2.toOutput();

        assertEquals(output1.id(), output2.id());
        assertNotEquals(output1.name(), output2.name());
    }

    @Test
    @DisplayName("Should create permission with same name but different ID")
    void shouldCreatePermissionWithSameNameButDifferentId() {
        Permission permission1 = new Permission(1L, "ADMIN");
        Permission permission2 = new Permission(2L, "ADMIN");

        OutputPermissionDTO output1 = permission1.toOutput();
        OutputPermissionDTO output2 = permission2.toOutput();

        assertNotEquals(output1.id(), output2.id());
        assertEquals(output1.name(), output2.name());
    }
}
