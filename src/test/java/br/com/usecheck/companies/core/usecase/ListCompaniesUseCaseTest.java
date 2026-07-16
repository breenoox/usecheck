package br.com.usecheck.companies.core.usecase;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.companies.core.domain.Company;
import br.com.usecheck.companies.core.dto.output.OutputCompanyDTO;
import br.com.usecheck.companies.core.gateway.ICompanyGateway;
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
@DisplayName("ListCompaniesUseCase Tests")
class ListCompaniesUseCaseTest {

    @Mock
    private ICompanyGateway companyGateway;

    private ListCompaniesUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new ListCompaniesUseCase(companyGateway);
    }

    @Test
    @DisplayName("Should map paginated companies to output DTOs preserving pagination metadata")
    void shouldReturnPaginatedCompanies() {
        Company company1 = Company.newCompany(1L, "Business 1", "Company 1", "11.111.111/0001-11");
        Company company2 = Company.newCompany(1L, "Business 2", "Company 2", "22.222.222/0001-22");
        PaginatedResponseDTO<Company> gatewayResponse = new PaginatedResponseDTO<>(
                List.of(company1, company2), 2, 1, 0, 10
        );
        when(companyGateway.findAllCompanies(0, 10)).thenReturn(gatewayResponse);

        PaginatedResponseDTO<OutputCompanyDTO> result = useCase.execute(0, 10);

        assertThat(result.items()).hasSize(2);
        assertThat(result.items().get(0).business_name()).isEqualTo("Business 1");
        assertThat(result.totalItems()).isEqualTo(2);
        assertThat(result.totalPages()).isEqualTo(1);
        assertThat(result.currentPage()).isEqualTo(0);
        assertThat(result.pageSize()).isEqualTo(10);
    }

    @Test
    @DisplayName("Should return an empty list when there are no companies")
    void shouldReturnEmptyListWhenNoCompaniesExist() {
        PaginatedResponseDTO<Company> gatewayResponse = new PaginatedResponseDTO<>(List.of(), 0, 0, 0, 10);
        when(companyGateway.findAllCompanies(0, 10)).thenReturn(gatewayResponse);

        PaginatedResponseDTO<OutputCompanyDTO> result = useCase.execute(0, 10);

        assertThat(result.items()).isEmpty();
        assertThat(result.totalItems()).isZero();
    }
}
