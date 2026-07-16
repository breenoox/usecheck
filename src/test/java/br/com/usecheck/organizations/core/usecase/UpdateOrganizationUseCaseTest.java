package br.com.usecheck.organizations.core.usecase;

import br.com.usecheck.organizations.core.domain.Organization;
import br.com.usecheck.organizations.core.dto.input.UpdateOrganizationDTO;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("UpdateOrganizationUseCase Tests")
class UpdateOrganizationUseCaseTest {

    @Mock
    private IOrganizationGateway organizationGateway;

    private UpdateOrganizationUseCase useCase;

    private static final Long TEST_ID = 1L;

    @BeforeEach
    void setUp() {
        useCase = new UpdateOrganizationUseCase(organizationGateway);
    }

    @Test
    @DisplayName("Should update an existing organization")
    void shouldUpdateOrganizationSuccessfully() {
        Organization existingOrganization = Organization.newOrganization("Old Name");
        UpdateOrganizationDTO dto = new UpdateOrganizationDTO("New Name", false);

        when(organizationGateway.findOrganizationById(TEST_ID)).thenReturn(Optional.of(existingOrganization));
        when(organizationGateway.update(any(Organization.class))).thenAnswer(invocation -> invocation.getArgument(0));

        OutputOrganizationDTO result = useCase.execute(TEST_ID, dto);

        assertThat(result.name()).isEqualTo("New Name");
        assertThat(result.active()).isFalse();
        verify(organizationGateway).update(existingOrganization);
    }

    @Test
    @DisplayName("Should throw OrganizationNotFoundException when organization does not exist")
    void shouldThrowWhenOrganizationNotFound() {
        UpdateOrganizationDTO dto = new UpdateOrganizationDTO("Name", true);
        when(organizationGateway.findOrganizationById(TEST_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(TEST_ID, dto))
                .isInstanceOf(OrganizationNotFoundException.class);

        verify(organizationGateway, never()).update(any());
    }
}
