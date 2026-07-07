package br.com.usecheck.organizations.core.usecase;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.organizations.core.domain.Organization;
import br.com.usecheck.organizations.core.dto.output.OutputOrganizationDTO;
import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;

public class ListOrganizationsUseCase {

    private final IOrganizationGateway organizationGateway;

    public ListOrganizationsUseCase(IOrganizationGateway organizationGateway) {
        this.organizationGateway = organizationGateway;
    }

    public PaginatedResponseDTO<OutputOrganizationDTO> execute(int start, int limit) {
        PaginatedResponseDTO<Organization> organizations = organizationGateway.findAllOrganizations(start, limit);
        
        var organizationsOutput = organizations.items().stream()
                .map(Organization::toOutput)
                .toList();

        return new PaginatedResponseDTO<>(
                organizationsOutput,
                organizations.totalItems(),
                organizations.totalPages(),
                organizations.currentPage(),
                organizations.pageSize()
        );
    }
}
