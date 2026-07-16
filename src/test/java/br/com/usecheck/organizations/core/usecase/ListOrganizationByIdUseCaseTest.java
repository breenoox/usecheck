package br.com.usecheck.organizations.core.usecase;

import br.com.usecheck.organizations.core.domain.Organization;
import br.com.usecheck.organizations.core.dto.output.OutputOrganizationDTO;
import br.com.usecheck.organizations.core.exception.OrganizationNotFoundException;
import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ListOrganizationByIdUseCase Tests")
class ListOrganizationByIdUseCaseTest {

    @Mock
    private IOrganizationGateway organizationGateway;

    private ListOrganizationByIdUseCase useCase;

    private static final Long TEST_ID = 1L;

    @BeforeEach
    void setUp() {
        useCase = new ListOrganizationByIdUseCase(organizationGateway);
    }

    @Test
    @DisplayName("Should return the organization when it exists")
    void shouldReturnOrganizationWhenFound() {
        Organization organization = Organization.newOrganization("Acme");
        when(organizationGateway.findOrganizationById(TEST_ID)).thenReturn(Optional.of(organization));

        OutputOrganizationDTO result = useCase.execute(TEST_ID);

        assertThat(result.name()).isEqualTo("Acme");
    }

    @Test
    @DisplayName("Should throw OrganizationNotFoundException when organization does not exist")
    void shouldThrowWhenOrganizationNotFound() {
        when(organizationGateway.findOrganizationById(TEST_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(TEST_ID))
                .isInstanceOf(OrganizationNotFoundException.class);
    }
}
