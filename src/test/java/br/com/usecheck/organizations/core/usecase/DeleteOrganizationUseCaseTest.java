package br.com.usecheck.organizations.core.usecase;

import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

@ExtendWith(MockitoExtension.class)
@DisplayName("DeleteOrganizationUseCase Tests")
class DeleteOrganizationUseCaseTest {

    @Mock
    private IOrganizationGateway organizationGateway;

    private DeleteOrganizationUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new DeleteOrganizationUseCase(organizationGateway);
    }

    @Test
    @DisplayName("Should delegate deletion to the gateway with the given id")
    void shouldDeleteOrganizationById() {
        Long id = 1L;

        useCase.execute(id);

        verify(organizationGateway, times(1)).deleteById(id);
        verifyNoMoreInteractions(organizationGateway);
    }
}
