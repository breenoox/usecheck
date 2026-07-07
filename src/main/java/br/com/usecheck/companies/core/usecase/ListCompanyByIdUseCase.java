package br.com.usecheck.companies.core.usecase;

import br.com.usecheck.companies.core.domain.Company;
import br.com.usecheck.companies.core.dto.output.OutputCompanyDTO;
import br.com.usecheck.companies.core.exception.CompanyNotFoundException;
import br.com.usecheck.companies.core.gateway.ICompanyGateway;

public class ListCompanyByIdUseCase {

    private final ICompanyGateway companyGateway;

    public ListCompanyByIdUseCase(ICompanyGateway companyGateway) {
        this.companyGateway = companyGateway;
    }

    public OutputCompanyDTO execute(Long id) {
        Company company = companyGateway.findCompanyById(id)
                .orElseThrow(() -> new CompanyNotFoundException(id));

        return company.toOutput();
    }
}
