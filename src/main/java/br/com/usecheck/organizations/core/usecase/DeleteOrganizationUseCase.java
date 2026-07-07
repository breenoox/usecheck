package br.com.usecheck.organizations.core.usecase;

import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;

public class DeleteOrganizationUseCase {

    private final IOrganizationGateway organizationGateway;

    public DeleteOrganizationUseCase(IOrganizationGateway organizationGateway) {
        this.organizationGateway = organizationGateway;
    }

    public void execute(Long id) {
        organizationGateway.deleteById(id);
    }
}
