package br.com.usecheck.companies.core.domain;

import br.com.usecheck.companies.core.dto.CompanyPersistenceDTO;
import br.com.usecheck.companies.core.dto.output.OutputCompanyDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Company Domain Tests")
class CompanyTest {

    private static final Long TEST_ORGANIZATION_ID = 1L;
    private static final String TEST_BUSINESS_NAME = "Tech Solutions";
    private static final String TEST_COMPANY_NAME = "Tech Solutions Ltda";
    private static final String TEST_CNPJ = "12.345.678/0001-90";

    @Nested
    @DisplayName("newCompany")
    class NewCompany {

        @Test
        @DisplayName("Should create a new active company with valid data")
        void shouldCreateNewCompanyWithValidData() {
            Company company = Company.newCompany(
                    TEST_ORGANIZATION_ID,
                    TEST_BUSINESS_NAME,
                    TEST_COMPANY_NAME,
                    TEST_CNPJ
            );

            assertThat(company).isNotNull();
            assertThat(company.getId()).isNull();
            assertThat(company.getOrganizationId()).isEqualTo(TEST_ORGANIZATION_ID);
            assertThat(company.getBusinessName()).isEqualTo(TEST_BUSINESS_NAME);
            assertThat(company.getCompanyName()).isEqualTo(TEST_COMPANY_NAME);
            assertThat(company.getCnpj()).isEqualTo(TEST_CNPJ);
            assertThat(company.isActive()).isTrue();
            assertThat(company.getCreatedAt()).isNotNull();
            assertThat(company.getUpdatedAt()).isNotNull();
        }

        @Test
        @DisplayName("Should throw NullPointerException when organization id is null")
        void shouldThrowWhenOrganizationIdIsNull() {
            assertThatThrownBy(() -> Company.newCompany(null, TEST_BUSINESS_NAME, TEST_COMPANY_NAME, TEST_CNPJ))
                    .isInstanceOf(NullPointerException.class)
                    .hasMessageContaining("Organization ID cannot be null");
        }

        @Test
        @DisplayName("Should throw NullPointerException when business name is null")
        void shouldThrowWhenBusinessNameIsNull() {
            assertThatThrownBy(() -> Company.newCompany(TEST_ORGANIZATION_ID, null, TEST_COMPANY_NAME, TEST_CNPJ))
                    .isInstanceOf(NullPointerException.class)
                    .hasMessageContaining("Business name cannot be null");
        }

        @Test
        @DisplayName("Should throw NullPointerException when company name is null")
        void shouldThrowWhenCompanyNameIsNull() {
            assertThatThrownBy(() -> Company.newCompany(TEST_ORGANIZATION_ID, TEST_BUSINESS_NAME, null, TEST_CNPJ))
                    .isInstanceOf(NullPointerException.class)
                    .hasMessageContaining("Company name cannot be null");
        }

        @Test
        @DisplayName("Should throw NullPointerException when CNPJ is null")
        void shouldThrowWhenCnpjIsNull() {
            assertThatThrownBy(() -> Company.newCompany(TEST_ORGANIZATION_ID, TEST_BUSINESS_NAME, TEST_COMPANY_NAME, null))
                    .isInstanceOf(NullPointerException.class)
                    .hasMessageContaining("CNPJ cannot be null");
        }
    }

    @Nested
    @DisplayName("updateCompany")
    class UpdateCompany {

        @Test
        @DisplayName("Should update all mutable fields")
        void shouldUpdateCompanyData() {
            Company company = Company.newCompany(TEST_ORGANIZATION_ID, TEST_BUSINESS_NAME, TEST_COMPANY_NAME, TEST_CNPJ);

            company.updateCompany("New Business", "New Business Ltda", "98.765.432/0001-12", false);

            assertThat(company.getBusinessName()).isEqualTo("New Business");
            assertThat(company.getCompanyName()).isEqualTo("New Business Ltda");
            assertThat(company.getCnpj()).isEqualTo("98.765.432/0001-12");
            assertThat(company.isActive()).isFalse();
        }

        @Test
        @DisplayName("Should not change organization id or created date")
        void shouldPreserveOrganizationIdAndCreatedAt() {
            Company company = Company.newCompany(TEST_ORGANIZATION_ID, TEST_BUSINESS_NAME, TEST_COMPANY_NAME, TEST_CNPJ);
            LocalDateTime originalCreatedAt = company.getCreatedAt();

            company.updateCompany("Other", "Other Ltda", "11.111.111/0001-11", true);

            assertThat(company.getOrganizationId()).isEqualTo(TEST_ORGANIZATION_ID);
            assertThat(company.getCreatedAt()).isEqualTo(originalCreatedAt);
        }
    }

    @Nested
    @DisplayName("toRestore")
    class ToRestore {

        @Test
        @DisplayName("Should restore a company preserving id and timestamps")
        void shouldRestoreCompanyFromPersistenceData() {
            LocalDateTime createdAt = LocalDateTime.now().minusDays(1);
            LocalDateTime updatedAt = LocalDateTime.now();
            Long companyId = 42L;

            Company company = Company.toRestore(
                    companyId,
                    TEST_ORGANIZATION_ID,
                    TEST_BUSINESS_NAME,
                    TEST_COMPANY_NAME,
                    TEST_CNPJ,
                    false,
                    createdAt,
                    updatedAt
            );

            assertThat(company.getId()).isEqualTo(companyId);
            assertThat(company.getOrganizationId()).isEqualTo(TEST_ORGANIZATION_ID);
            assertThat(company.isActive()).isFalse();
            assertThat(company.getCreatedAt()).isEqualTo(createdAt);
            assertThat(company.getUpdatedAt()).isEqualTo(updatedAt);
        }
    }

    @Nested
    @DisplayName("conversions")
    class Conversions {

        @Test
        @DisplayName("Should convert company to output DTO")
        void shouldConvertCompanyToOutputDTO() {
            Company company = Company.newCompany(TEST_ORGANIZATION_ID, TEST_BUSINESS_NAME, TEST_COMPANY_NAME, TEST_CNPJ);

            OutputCompanyDTO output = company.toOutput();

            assertThat(output.organization_id()).isEqualTo(TEST_ORGANIZATION_ID);
            assertThat(output.business_name()).isEqualTo(TEST_BUSINESS_NAME);
            assertThat(output.company_name()).isEqualTo(TEST_COMPANY_NAME);
            assertThat(output.cnpj()).isEqualTo(TEST_CNPJ);
            assertThat(output.active()).isTrue();
            assertThat(output.created_at()).isNotNull();
        }

        @Test
        @DisplayName("Should convert company to persistence DTO")
        void shouldConvertCompanyToPersistenceDTO() {
            Company company = Company.newCompany(TEST_ORGANIZATION_ID, TEST_BUSINESS_NAME, TEST_COMPANY_NAME, TEST_CNPJ);

            CompanyPersistenceDTO persistence = company.toPersistence();

            assertThat(persistence.organizationId()).isEqualTo(TEST_ORGANIZATION_ID);
            assertThat(persistence.businessName()).isEqualTo(TEST_BUSINESS_NAME);
            assertThat(persistence.companyName()).isEqualTo(TEST_COMPANY_NAME);
            assertThat(persistence.cnpj()).isEqualTo(TEST_CNPJ);
            assertThat(persistence.active()).isTrue();
        }
    }
}
