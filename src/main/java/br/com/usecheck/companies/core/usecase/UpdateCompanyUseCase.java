package br.com.usecheck.companies.core.usecase;

import br.com.usecheck.companies.core.domain.Company;
import br.com.usecheck.companies.core.dto.input.UpdateCompanyDTO;
import br.com.usecheck.companies.core.dto.output.OutputCompanyDTO;
import br.com.usecheck.companies.core.exception.CompanyNotFoundException;
import br.com.usecheck.companies.core.gateway.ICompanyGateway;

public class UpdateCompanyUseCase {

    private final ICompanyGateway companyGateway;

    public UpdateCompanyUseCase(ICompanyGateway companyGateway) {
        this.companyGateway = companyGateway;
    }

    public OutputCompanyDTO execute(Long id, UpdateCompanyDTO dto) {
        Company company = companyGateway.findCompanyById(id)
                .orElseThrow(() -> new CompanyNotFoundException(id));

        company.updateCompany(
                dto.businessName(),
                dto.companyName(),
                dto.cnpj(),
                dto.active()
        );

        Company updatedCompany = companyGateway.update(company);

        return updatedCompany.toOutput();
    }
}
