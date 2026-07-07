package br.com.usecheck.organizations.core.usecase;

import br.com.usecheck.organizations.core.domain.Organization;
import br.com.usecheck.organizations.core.dto.input.UpdateOrganizationDTO;
import br.com.usecheck.organizations.core.dto.output.OutputOrganizationDTO;
import br.com.usecheck.organizations.core.exception.OrganizationNotFoundException;
import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;

public class UpdateOrganizationUseCase {

    private final IOrganizationGateway organizationGateway;

    public UpdateOrganizationUseCase(IOrganizationGateway organizationGateway) {
        this.organizationGateway = organizationGateway;
    }

    public OutputOrganizationDTO execute(Long id, UpdateOrganizationDTO dto) {
        Organization organization = organizationGateway.findOrganizationById(id)
                .orElseThrow(() -> new OrganizationNotFoundException("Organization not found with id: " + id));

        organization.updateOrganization(
                dto.name(),
                dto.active()
        );

        Organization updatedOrganization = organizationGateway.update(organization);

        return updatedOrganization.toOutput();
    }
}
