package br.com.usecheck.companies.core.usecase;

import br.com.usecheck.companies.core.domain.Company;
import br.com.usecheck.companies.core.dto.input.CreateCompanyDTO;
import br.com.usecheck.companies.core.dto.output.OutputCompanyDTO;
import br.com.usecheck.companies.core.exception.CompanyExistByCnpjException;
import br.com.usecheck.companies.core.exception.OrganizationNotExistException;
import br.com.usecheck.companies.core.gateway.ICompanyGateway;
import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;

public class CreateCompanyUseCase {

    private final ICompanyGateway companyGateway;
    private final IOrganizationGateway organizationGateway;

    public CreateCompanyUseCase(
            ICompanyGateway companyGateway,
            IOrganizationGateway organizationGateway
    ) {
        this.companyGateway = companyGateway;
        this.organizationGateway = organizationGateway;
    }

    public OutputCompanyDTO execute(CreateCompanyDTO dto) {
        if(!organizationGateway.existsById(dto.organizationId()))
            throw new OrganizationNotExistException(dto.organizationId());

        if(companyGateway.existByCnpj(dto.cnpj()))
            throw new CompanyExistByCnpjException(dto.cnpj());

        Company newCompany = Company.newCompany(
                dto.organizationId(),
                dto.businessName(),
                dto.companyName(),
                dto.cnpj()
        );

        Company createdCompany = companyGateway.save(newCompany);
        return createdCompany.toOutput();
    }
}

