package br.com.usecheck.companies.infra.config;

import br.com.usecheck.companies.core.gateway.ICompanyGateway;
import br.com.usecheck.companies.core.usecase.*;
import br.com.usecheck.companies.infra.gateway.CompanyGatewayImp;
import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CompanyBeanConfiguration {

    @Bean
    public CreateCompanyUseCase createCompanyUseCase(
            ICompanyGateway companyGateway,
            IOrganizationGateway organizationGateway
    ) {
        return new CreateCompanyUseCase(companyGateway, organizationGateway);
    }

    @Bean
    public UpdateCompanyUseCase updateCompanyUseCase(ICompanyGateway companyGateway) {
        return new UpdateCompanyUseCase(companyGateway);
    }

    @Bean
    public ListCompanyByIdUseCase listCompanyByIdUseCase(ICompanyGateway companyGateway) {
        return new ListCompanyByIdUseCase(companyGateway);
    }

    @Bean
    public ListCompaniesUseCase listCompaniesUseCase(ICompanyGateway companyGateway) {
        return new ListCompaniesUseCase(companyGateway);
    }

    @Bean
    public DeleteCompanyUseCase deleteCompanyUseCase(ICompanyGateway companyGateway) {
        return new DeleteCompanyUseCase(companyGateway);
    }
}

