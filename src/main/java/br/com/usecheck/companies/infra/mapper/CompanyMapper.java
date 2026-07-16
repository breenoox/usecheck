package br.com.usecheck.companies.infra.mapper;

import br.com.usecheck.companies.core.domain.Company;
import br.com.usecheck.companies.core.dto.CompanyPersistenceDTO;
import br.com.usecheck.companies.infra.entity.CompanyEntity;
import br.com.usecheck.organizations.infra.entity.OrganizationEntity;

public class CompanyMapper {

    public static CompanyEntity toEntity(Company company, OrganizationEntity organizationEntity) {
        CompanyPersistenceDTO companyPersistenceDTO = company.toPersistence();

        return new CompanyEntity(
                companyPersistenceDTO.id(),
                organizationEntity,
                companyPersistenceDTO.businessName(),
                companyPersistenceDTO.companyName(),
                companyPersistenceDTO.cnpj(),
                companyPersistenceDTO.active(),
                companyPersistenceDTO.createdAt(),
                companyPersistenceDTO.updatedAt()
        );
    }

    public static Company toDomain(CompanyEntity companyEntity) {
        return Company.toRestore(
                companyEntity.getId(),
                companyEntity.getOrganization().getId(),
                companyEntity.getBusiness_name(),
                companyEntity.getCompany_name(),
                companyEntity.getCnpj(),
                companyEntity.isActive(),
                companyEntity.getCreated_at(),
                companyEntity.getUpdated_at()
        );
    }
}

