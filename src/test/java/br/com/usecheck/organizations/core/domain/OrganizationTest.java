package br.com.usecheck.organizations.core.domain;

import br.com.usecheck.organizations.core.dto.OrganizationPersistenceDTO;
import br.com.usecheck.organizations.core.dto.output.OutputOrganizationDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Organization Domain Tests")
class OrganizationTest {

    private static final String TEST_NAME = "Acme Corporation";

    @Nested
    @DisplayName("newOrganization")
    class NewOrganization {

        @Test
        @DisplayName("Should create a new active organization with valid data")
        void shouldCreateNewOrganizationWithValidData() {
            Organization organization = Organization.newOrganization(TEST_NAME);

            OutputOrganizationDTO output = organization.toOutput();
            assertThat(output.name()).isEqualTo(TEST_NAME);
            assertThat(output.active()).isTrue();
            assertThat(output.created_at()).isNotNull();
        }

        @Test
        @DisplayName("Should throw NullPointerException when name is null")
        void shouldThrowWhenNameIsNull() {
            assertThatThrownBy(() -> Organization.newOrganization(null))
                    .isInstanceOf(NullPointerException.class)
                    .hasMessageContaining("Name cannot be null");
        }
    }

    @Nested
    @DisplayName("updateOrganization")
    class UpdateOrganization {

        @Test
        @DisplayName("Should update name and active status")
        void shouldUpdateOrganizationData() {
            Organization organization = Organization.newOrganization(TEST_NAME);

            organization.updateOrganization("New Corporation", false);

            OutputOrganizationDTO output = organization.toOutput();
            assertThat(output.name()).isEqualTo("New Corporation");
            assertThat(output.active()).isFalse();
        }

        @Test
        @DisplayName("Should update the updatedAt timestamp")
        void shouldUpdateTimestampOnUpdate() throws InterruptedException {
            Organization organization = Organization.newOrganization(TEST_NAME);
            LocalDateTime originalUpdatedAt = organization.toPersistence().updatedAt();

            Thread.sleep(5);
            organization.updateOrganization(TEST_NAME, true);

            assertThat(organization.toPersistence().updatedAt()).isAfter(originalUpdatedAt);
        }
    }

    @Nested
    @DisplayName("toRestore")
    class ToRestore {

        @Test
        @DisplayName("Should restore an organization preserving id and timestamps")
        void shouldRestoreOrganizationFromPersistenceData() {
            LocalDateTime now = LocalDateTime.now();
            Long organizationId = 999L;

            Organization organization = Organization.toRestore(organizationId, TEST_NAME, false, now, now);

            assertThat(organization.toPersistence().id()).isEqualTo(organizationId);
            assertThat(organization.toOutput().active()).isFalse();
        }
    }

    @Nested
    @DisplayName("conversions")
    class Conversions {

        @Test
        @DisplayName("Should convert organization to persistence DTO")
        void shouldConvertOrganizationToPersistenceDTO() {
            Organization organization = Organization.newOrganization(TEST_NAME);

            OrganizationPersistenceDTO persistence = organization.toPersistence();

            assertThat(persistence.name()).isEqualTo(TEST_NAME);
            assertThat(persistence.active()).isTrue();
        }
    }
}
