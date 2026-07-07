package br.com.usecheck.organizations.core.usecase;

import br.com.usecheck.organizations.core.domain.Organization;
import br.com.usecheck.organizations.core.dto.input.CreateOrganizationDTO;
import br.com.usecheck.organizations.core.dto.output.OutputOrganizationDTO;
import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;

public class CreateOrganizationUseCase {

    private final IOrganizationGateway organizationGateway;

    public CreateOrganizationUseCase(IOrganizationGateway organizationGateway) {
        this.organizationGateway = organizationGateway;
    }

    public OutputOrganizationDTO execute(CreateOrganizationDTO dto) {
        Organization newOrganization = Organization.newOrganization(
                dto.name()
        );

        Organization createdOrganization = organizationGateway.save(newOrganization);
        return createdOrganization.toOutput();
    }
}
