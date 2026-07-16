package br.com.usecheck.companies.core.usecase;

import br.com.usecheck.companies.core.domain.Company;
import br.com.usecheck.companies.core.dto.input.UpdateCompanyDTO;
import br.com.usecheck.companies.core.dto.output.OutputCompanyDTO;
import br.com.usecheck.companies.core.exception.CompanyNotFoundException;
import br.com.usecheck.companies.core.gateway.ICompanyGateway;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("UpdateCompanyUseCase Tests")
class UpdateCompanyUseCaseTest {

    @Mock
    private ICompanyGateway companyGateway;

    private UpdateCompanyUseCase useCase;

    private static final Long TEST_ID = 1L;

    @BeforeEach
    void setUp() {
        useCase = new UpdateCompanyUseCase(companyGateway);
    }

    @Test
    @DisplayName("Should update an existing company")
    void shouldUpdateCompanySuccessfully() {
        Company existingCompany = Company.newCompany(1L, "Old Business", "Old Company", "11.111.111/0001-11");
        UpdateCompanyDTO dto = new UpdateCompanyDTO("New Business", "New Company", "22.222.222/0001-22", false);

        when(companyGateway.findCompanyById(TEST_ID)).thenReturn(Optional.of(existingCompany));
        when(companyGateway.update(any(Company.class))).thenAnswer(invocation -> invocation.getArgument(0));

        OutputCompanyDTO result = useCase.execute(TEST_ID, dto);

        assertThat(result.business_name()).isEqualTo("New Business");
        assertThat(result.company_name()).isEqualTo("New Company");
        assertThat(result.cnpj()).isEqualTo("22.222.222/0001-22");
        assertThat(result.active()).isFalse();
        verify(companyGateway).update(existingCompany);
    }

    @Test
    @DisplayName("Should throw CompanyNotFoundException when company does not exist")
    void shouldThrowWhenCompanyNotFound() {
        UpdateCompanyDTO dto = new UpdateCompanyDTO("Business", "Company", "33.333.333/0001-33", true);
        when(companyGateway.findCompanyById(TEST_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(TEST_ID, dto))
                .isInstanceOf(CompanyNotFoundException.class);

        verify(companyGateway, never()).update(any());
    }
}
