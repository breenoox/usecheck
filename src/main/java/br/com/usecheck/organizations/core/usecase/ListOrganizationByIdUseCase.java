package br.com.usecheck.organizations.core.usecase;

import br.com.usecheck.organizations.core.domain.Organization;
import br.com.usecheck.organizations.core.dto.output.OutputOrganizationDTO;
import br.com.usecheck.organizations.core.exception.OrganizationNotFoundException;
import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;

public class ListOrganizationByIdUseCase {

    private final IOrganizationGateway organizationGateway;

    public ListOrganizationByIdUseCase(IOrganizationGateway organizationGateway) {
        this.organizationGateway = organizationGateway;
    }

    public OutputOrganizationDTO execute(Long id) {
        Organization organization = organizationGateway.findOrganizationById(id)
                .orElseThrow(() -> new OrganizationNotFoundException("Organization not found with id: " + id));

        return organization.toOutput();
    }
}
