package br.com.usecheck.organizations.infra.mapper;

import br.com.usecheck.organizations.core.domain.Organization;
import br.com.usecheck.organizations.core.dto.OrganizationPersistenceDTO;
import br.com.usecheck.organizations.infra.entity.OrganizationEntity;

public class OrganizationMapper {

    public static OrganizationEntity toEntity(Organization organization) {
        OrganizationPersistenceDTO organizationPersistenceDTO = organization.toPersistence();

        return new OrganizationEntity(
                organizationPersistenceDTO.id(),
                organizationPersistenceDTO.name(),
                organizationPersistenceDTO.active(),
                organizationPersistenceDTO.createdAt(),
                organizationPersistenceDTO.updatedAt()
        );
    }

    public static Organization toDomain(OrganizationEntity organizationEntity) {
        return Organization.toRestore(
                organizationEntity.getId(),
                organizationEntity.getName(),
                organizationEntity.isActive(),
                organizationEntity.getCreated_at(),
                organizationEntity.getUpdated_at()
        );
    }
}
