package br.com.usecheck.organizations.infra.gateway;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.organizations.core.domain.Organization;
import br.com.usecheck.organizations.core.gateway.IOrganizationGateway;
import br.com.usecheck.organizations.infra.entity.OrganizationEntity;
import br.com.usecheck.organizations.infra.mapper.OrganizationMapper;
import br.com.usecheck.organizations.infra.repository.OrganizationJpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class OrganizationGatewayImp implements IOrganizationGateway {

    private final OrganizationJpaRepository organizationJpaRepository;

    public OrganizationGatewayImp(OrganizationJpaRepository organizationJpaRepository) {
        this.organizationJpaRepository = organizationJpaRepository;
    }

    @Override
    public Organization save(Organization organization) {
        OrganizationEntity organizationEntity = OrganizationMapper.toEntity(organization);
        OrganizationEntity savedOrganizationEntity = organizationJpaRepository.save(organizationEntity);
        return OrganizationMapper.toDomain(savedOrganizationEntity);
    }

    @Override
    public Organization update(Organization organization) {
        OrganizationEntity organizationEntity = OrganizationMapper.toEntity(organization);
        OrganizationEntity savedOrganizationEntity = organizationJpaRepository.save(organizationEntity);
        return OrganizationMapper.toDomain(savedOrganizationEntity);
    }

    @Override
    public Optional<Organization> findOrganizationById(Long id) {
        return organizationJpaRepository.findById(id).map(OrganizationMapper::toDomain);
    }

    @Override
    public PaginatedResponseDTO<Organization> findAllOrganizations(int start, int limit) {
        var pageable = org.springframework.data.domain.PageRequest.of(start, limit);
        var organizationPage = organizationJpaRepository.findAll(pageable);
        var organizations = organizationPage.getContent().stream().map(OrganizationMapper::toDomain).toList();

        return new PaginatedResponseDTO<>(
                organizations,
                (int) organizationPage.getTotalElements(),
                organizationPage.getTotalPages(),
                organizationPage.getNumber(),
                organizationPage.getSize()
        );
    }

    @Override
    public boolean existsById(Long id) {
        return organizationJpaRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        organizationJpaRepository.deleteById(id);
    }
}
