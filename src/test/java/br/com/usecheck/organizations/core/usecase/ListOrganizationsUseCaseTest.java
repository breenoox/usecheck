package br.com.usecheck.organizations.core.usecase;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.organizations.core.domain.Organization;
import br.com.usecheck.organizations.core.dto.output.OutputOrganizationDTO;
import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ListOrganizationsUseCase Tests")
class ListOrganizationsUseCaseTest {

    @Mock
    private IOrganizationGateway organizationGateway;

    private ListOrganizationsUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new ListOrganizationsUseCase(organizationGateway);
    }

    @Test
    @DisplayName("Should map paginated organizations to output DTOs preserving pagination metadata")
    void shouldReturnPaginatedOrganizations() {
        Organization org1 = Organization.newOrganization("Org 1");
        Organization org2 = Organization.newOrganization("Org 2");
        PaginatedResponseDTO<Organization> gatewayResponse = new PaginatedResponseDTO<>(
                List.of(org1, org2), 2, 1, 0, 10
        );
        when(organizationGateway.findAllOrganizations(0, 10)).thenReturn(gatewayResponse);

        PaginatedResponseDTO<OutputOrganizationDTO> result = useCase.execute(0, 10);

        assertThat(result.items()).hasSize(2);
        assertThat(result.items().get(0).name()).isEqualTo("Org 1");
        assertThat(result.totalItems()).isEqualTo(2);
        assertThat(result.totalPages()).isEqualTo(1);
    }

    @Test
    @DisplayName("Should return an empty list when there are no organizations")
    void shouldReturnEmptyListWhenNoOrganizationsExist() {
        PaginatedResponseDTO<Organization> gatewayResponse = new PaginatedResponseDTO<>(List.of(), 0, 0, 0, 10);
        when(organizationGateway.findAllOrganizations(0, 10)).thenReturn(gatewayResponse);

        PaginatedResponseDTO<OutputOrganizationDTO> result = useCase.execute(0, 10);

        assertThat(result.items()).isEmpty();
        assertThat(result.totalItems()).isZero();
    }
}
