package br.com.usecheck.organizations.core.usecase;

import br.com.usecheck.organizations.core.domain.Organization;
import br.com.usecheck.organizations.core.dto.input.CreateOrganizationDTO;
import br.com.usecheck.organizations.core.dto.output.OutputOrganizationDTO;
import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("CreateOrganizationUseCase Tests")
class CreateOrganizationUseCaseTest {

    @Mock
    private IOrganizationGateway organizationGateway;

    private CreateOrganizationUseCase useCase;

    private static final String TEST_NAME = "Acme Corporation";

    @BeforeEach
    void setUp() {
        useCase = new CreateOrganizationUseCase(organizationGateway);
    }

    @Test
    @DisplayName("Should create organization successfully with valid data")
    void shouldCreateOrganizationSuccessfullyWithValidData() {
        CreateOrganizationDTO dto = new CreateOrganizationDTO(TEST_NAME);
        Organization organization = Organization.newOrganization(TEST_NAME);
        when(organizationGateway.save(any(Organization.class))).thenReturn(organization);

        OutputOrganizationDTO result = useCase.execute(dto);

        assertThat(result.name()).isEqualTo(TEST_NAME);
        assertThat(result.active()).isTrue();
    }

    @Test
    @DisplayName("Should build the organization from the DTO before saving")
    void shouldBuildOrganizationFromDtoBeforeSaving() {
        CreateOrganizationDTO dto = new CreateOrganizationDTO(TEST_NAME);
        Organization organization = Organization.newOrganization(TEST_NAME);
        when(organizationGateway.save(any(Organization.class))).thenReturn(organization);

        useCase.execute(dto);

        ArgumentCaptor<Organization> captor = ArgumentCaptor.forClass(Organization.class);
        verify(organizationGateway).save(captor.capture());
        assertThat(captor.getValue().toOutput().name()).isEqualTo(TEST_NAME);
    }
}
