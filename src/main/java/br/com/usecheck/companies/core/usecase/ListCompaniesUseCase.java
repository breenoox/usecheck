package br.com.usecheck.companies.core.usecase;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.companies.core.domain.Company;
import br.com.usecheck.companies.core.dto.output.OutputCompanyDTO;
import br.com.usecheck.companies.core.gateway.ICompanyGateway;

public class ListCompaniesUseCase {

    private final ICompanyGateway companyGateway;

    public ListCompaniesUseCase(ICompanyGateway companyGateway) {
        this.companyGateway = companyGateway;
    }

    public PaginatedResponseDTO<OutputCompanyDTO> execute(int start, int limit) {
        PaginatedResponseDTO<Company> companies = companyGateway.findAllCompanies(start, limit);
        
        var companiesOutput = companies.items().stream()
                .map(Company::toOutput)
                .toList();

        return new PaginatedResponseDTO<>(
                companiesOutput,
                companies.totalItems(),
                companies.totalPages(),
                companies.currentPage(),
                companies.pageSize()
        );
    }
}
