package br.com.usecheck.organizations.infra.config;

import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;
import br.com.usecheck.organizations.core.usecase.*;
import br.com.usecheck.organizations.infra.gateway.OrganizationGatewayImp;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrganizationBeanConfiguration {

    @Bean
    public CreateOrganizationUseCase createOrganizationUseCase(IOrganizationGateway organizationGateway) {
        return new CreateOrganizationUseCase(organizationGateway);
    }

    @Bean
    public UpdateOrganizationUseCase updateOrganizationUseCase(IOrganizationGateway organizationGateway) {
        return new UpdateOrganizationUseCase(organizationGateway);
    }

    @Bean
    public ListOrganizationByIdUseCase listOrganizationByIdUseCase(IOrganizationGateway organizationGateway) {
        return new ListOrganizationByIdUseCase(organizationGateway);
    }

    @Bean
    public ListOrganizationsUseCase listOrganizationsUseCase(IOrganizationGateway organizationGateway) {
        return new ListOrganizationsUseCase(organizationGateway);
    }

    @Bean
    public DeleteOrganizationUseCase deleteOrganizationUseCase(IOrganizationGateway organizationGateway) {
        return new DeleteOrganizationUseCase(organizationGateway);
    }
}
