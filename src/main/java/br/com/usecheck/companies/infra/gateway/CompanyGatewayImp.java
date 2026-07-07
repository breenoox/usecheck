package br.com.usecheck.companies.infra.gateway;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.companies.core.domain.Company;
import br.com.usecheck.companies.core.gateway.ICompanyGateway;
import br.com.usecheck.companies.infra.entity.CompanyEntity;
import br.com.usecheck.companies.infra.mapper.CompanyMapper;
import br.com.usecheck.companies.infra.repository.CompanyJpaRepository;
import br.com.usecheck.organizations.infra.entity.OrganizationEntity;
import br.com.usecheck.organizations.infra.repository.OrganizationJpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CompanyGatewayImp implements ICompanyGateway {

    private final CompanyJpaRepository companyJpaRepository;
    private final OrganizationJpaRepository organizationJpaRepository;

    public CompanyGatewayImp(
            CompanyJpaRepository companyJpaRepository,
            OrganizationJpaRepository organizationJpaRepository
    ) {
        this.companyJpaRepository = companyJpaRepository;
        this.organizationJpaRepository = organizationJpaRepository;
    }

@Override
    public Company save(Company company) {
        Long organizationId = company.toPersistence().organizationId();
        OrganizationEntity organizationEntity = organizationJpaRepository.findById(organizationId)
                .orElseThrow(() -> new IllegalArgumentException("Organization not found"));

        CompanyEntity companyEntity = CompanyMapper.toEntity(company, organizationEntity);
        CompanyEntity savedCompanyEntity = companyJpaRepository.save(companyEntity);
        return CompanyMapper.toDomain(savedCompanyEntity);
    }

    @Override
    public Company update(Company company) {
        Long organizationId = company.toPersistence().organizationId();
        OrganizationEntity organizationEntity = organizationJpaRepository.findById(organizationId)
                .orElseThrow(() -> new IllegalArgumentException("Organization not found"));

        CompanyEntity companyEntity = CompanyMapper.toEntity(company, organizationEntity);
        CompanyEntity savedCompanyEntity = companyJpaRepository.save(companyEntity);
        return CompanyMapper.toDomain(savedCompanyEntity);
    }

    @Override
    public Optional<Company> findCompanyById(Long id) {
        return companyJpaRepository.findById(id).map(CompanyMapper::toDomain);
    }

    @Override
    public PaginatedResponseDTO<Company> findAllCompanies(int start, int limit) {
        var pageable = org.springframework.data.domain.PageRequest.of(start, limit);
        var companyPage = companyJpaRepository.findAll(pageable);
        var companies = companyPage.getContent().stream().map(CompanyMapper::toDomain).toList();

        return new PaginatedResponseDTO<>(
                companies,
                (int) companyPage.getTotalElements(),
                companyPage.getTotalPages(),
                companyPage.getNumber(),
                companyPage.getSize()
        );
    }

    @Override
    public boolean existByCnpj(String cnpj) {
        return companyJpaRepository.existsByCnpj(cnpj);
    }

    @Override
    public void deleteById(Long id) {
        companyJpaRepository.deleteById(id);
    }
}

