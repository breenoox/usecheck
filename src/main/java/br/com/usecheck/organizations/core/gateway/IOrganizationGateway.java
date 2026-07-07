package br.com.usecheck.organizations.core.gateway;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.organizations.core.domain.Organization;

import java.util.Optional;

public interface IOrganizationGateway {
    Organization save(Organization organization);
    Organization update(Organization organization);
    Optional<Organization> findOrganizationById(Long id);
    PaginatedResponseDTO<Organization> findAllOrganizations(int start, int limit);
    boolean existsById(Long id);
    void deleteById(Long id);
}
