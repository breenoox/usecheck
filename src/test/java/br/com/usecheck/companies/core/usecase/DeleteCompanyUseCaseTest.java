package br.com.usecheck.companies.core.usecase;

import br.com.usecheck.companies.core.gateway.ICompanyGateway;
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
@DisplayName("DeleteCompanyUseCase Tests")
class DeleteCompanyUseCaseTest {

    @Mock
    private ICompanyGateway companyGateway;

    private DeleteCompanyUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new DeleteCompanyUseCase(companyGateway);
    }

    @Test
    @DisplayName("Should delegate deletion to the gateway with the given id")
    void shouldDeleteCompanyById() {
        Long id = 1L;

        useCase.execute(id);

        verify(companyGateway, times(1)).deleteById(id);
        verifyNoMoreInteractions(companyGateway);
    }
}
