package br.com.usecheck.companies.core.usecase;

import br.com.usecheck.companies.core.domain.Company;
import br.com.usecheck.companies.core.dto.input.CreateCompanyDTO;
import br.com.usecheck.companies.core.dto.output.OutputCompanyDTO;
import br.com.usecheck.companies.core.exception.CompanyExistByCnpjException;
import br.com.usecheck.companies.core.exception.OrganizationNotExistException;
import br.com.usecheck.companies.core.gateway.ICompanyGateway;
import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CreateCompanyUseCase Tests")
class CreateCompanyUseCaseTest {

    @Mock
    private ICompanyGateway companyGateway;

    @Mock
    private IOrganizationGateway organizationGateway;

    private CreateCompanyUseCase useCase;

    private static final Long TEST_ORGANIZATION_ID = 1L;
    private static final String TEST_BUSINESS_NAME = "Tech Solutions";
    private static final String TEST_COMPANY_NAME = "Tech Solutions Ltda";
    private static final String TEST_CNPJ = "12.345.678/0001-90";

    private final CreateCompanyDTO dto = new CreateCompanyDTO(
            TEST_ORGANIZATION_ID, TEST_BUSINESS_NAME, TEST_COMPANY_NAME, TEST_CNPJ, true
    );

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        useCase = new CreateCompanyUseCase(companyGateway, organizationGateway);
    }

    @Test
    @DisplayName("Should create company when organization exists and CNPJ is unique")
    void shouldCreateCompanySuccessfullyWithValidData() {
        Company savedCompany = Company.newCompany(TEST_ORGANIZATION_ID, TEST_BUSINESS_NAME, TEST_COMPANY_NAME, TEST_CNPJ);

        when(organizationGateway.existsById(TEST_ORGANIZATION_ID)).thenReturn(true);
        when(companyGateway.existByCnpj(TEST_CNPJ)).thenReturn(false);
        when(companyGateway.save(any(Company.class))).thenReturn(savedCompany);

        OutputCompanyDTO result = useCase.execute(dto);

        assertThat(result.organization_id()).isEqualTo(TEST_ORGANIZATION_ID);
        assertThat(result.business_name()).isEqualTo(TEST_BUSINESS_NAME);
        assertThat(result.company_name()).isEqualTo(TEST_COMPANY_NAME);
        assertThat(result.cnpj()).isEqualTo(TEST_CNPJ);
        assertThat(result.active()).isTrue();
    }

    @Test
    @DisplayName("Should pass a company built from the DTO to the gateway")
    void shouldBuildCompanyFromDtoBeforeSaving() {
        Company savedCompany = Company.newCompany(TEST_ORGANIZATION_ID, TEST_BUSINESS_NAME, TEST_COMPANY_NAME, TEST_CNPJ);
        when(organizationGateway.existsById(TEST_ORGANIZATION_ID)).thenReturn(true);
        when(companyGateway.existByCnpj(TEST_CNPJ)).thenReturn(false);
        when(companyGateway.save(any(Company.class))).thenReturn(savedCompany);

        useCase.execute(dto);

        ArgumentCaptor<Company> captor = ArgumentCaptor.forClass(Company.class);
        verify(companyGateway).save(captor.capture());
        Company captured = captor.getValue();
        assertThat(captured.getOrganizationId()).isEqualTo(TEST_ORGANIZATION_ID);
        assertThat(captured.getCnpj()).isEqualTo(TEST_CNPJ);
    }

    @Test
    @DisplayName("Should throw OrganizationNotExistException when organization does not exist")
    void shouldThrowWhenOrganizationDoesNotExist() {
        when(organizationGateway.existsById(TEST_ORGANIZATION_ID)).thenReturn(false);

        assertThatThrownBy(() -> useCase.execute(dto))
                .isInstanceOf(OrganizationNotExistException.class);

        verify(companyGateway, never()).existByCnpj(any());
        verify(companyGateway, never()).save(any());
    }

    @Test
    @DisplayName("Should throw CompanyExistByCnpjException when CNPJ already exists")
    void shouldThrowWhenCnpjAlreadyExists() {
        when(organizationGateway.existsById(TEST_ORGANIZATION_ID)).thenReturn(true);
        when(companyGateway.existByCnpj(TEST_CNPJ)).thenReturn(true);

        assertThatThrownBy(() -> useCase.execute(dto))
                .isInstanceOf(CompanyExistByCnpjException.class);

        verify(companyGateway, never()).save(any());
    }

    @Test
    @DisplayName("Should validate organization existence before CNPJ uniqueness")
    void shouldCallGatewaysInCorrectOrder() {
        Company savedCompany = Company.newCompany(TEST_ORGANIZATION_ID, TEST_BUSINESS_NAME, TEST_COMPANY_NAME, TEST_CNPJ);
        when(organizationGateway.existsById(TEST_ORGANIZATION_ID)).thenReturn(true);
        when(companyGateway.existByCnpj(TEST_CNPJ)).thenReturn(false);
        when(companyGateway.save(any(Company.class))).thenReturn(savedCompany);

        useCase.execute(dto);

        InOrder inOrder = inOrder(organizationGateway, companyGateway);
        inOrder.verify(organizationGateway).existsById(TEST_ORGANIZATION_ID);
        inOrder.verify(companyGateway).existByCnpj(TEST_CNPJ);
        inOrder.verify(companyGateway).save(any(Company.class));
    }
}
