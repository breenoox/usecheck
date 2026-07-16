package br.com.usecheck.companies.core.usecase;

import br.com.usecheck.companies.core.domain.Company;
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
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ListCompanyByIdUseCase Tests")
class ListCompanyByIdUseCaseTest {

    @Mock
    private ICompanyGateway companyGateway;

    private ListCompanyByIdUseCase useCase;

    private static final Long TEST_ID = 1L;

    @BeforeEach
    void setUp() {
        useCase = new ListCompanyByIdUseCase(companyGateway);
    }

    @Test
    @DisplayName("Should return the company when it exists")
    void shouldReturnCompanyWhenFound() {
        Company company = Company.newCompany(1L, "Business", "Company", "12.345.678/0001-90");
        when(companyGateway.findCompanyById(TEST_ID)).thenReturn(Optional.of(company));

        OutputCompanyDTO result = useCase.execute(TEST_ID);

        assertThat(result.business_name()).isEqualTo("Business");
        assertThat(result.company_name()).isEqualTo("Company");
    }

    @Test
    @DisplayName("Should throw CompanyNotFoundException when company does not exist")
    void shouldThrowWhenCompanyNotFound() {
        when(companyGateway.findCompanyById(TEST_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(TEST_ID))
                .isInstanceOf(CompanyNotFoundException.class);
    }
}
