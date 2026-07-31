package br.com.usecheck.closings.infra.gateway;

import br.com.usecheck.closings.core.domain.CompanyClosingTemplate;
import br.com.usecheck.closings.core.dto.CompanyClosingTemplateDTO;
import br.com.usecheck.closings.core.exception.ClosingTemplateNotFoundException;
import br.com.usecheck.closings.core.gateway.ICompanyClosingTemplateGateway;
import br.com.usecheck.closings.infra.entity.ClosingTemplateEntity;
import br.com.usecheck.closings.infra.entity.CompanyClosingTemplateEntity;
import br.com.usecheck.closings.infra.mapper.CompanyClosingTemplateMapper;
import br.com.usecheck.closings.infra.repository.ClosingTemplateJpaRepository;
import br.com.usecheck.closings.infra.repository.CompanyClosingTemplateJpaRepository;
import br.com.usecheck.companies.core.domain.Company;
import br.com.usecheck.companies.core.gateway.ICompanyGateway;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * The company-to-closing-template assignment is owned by the closings
 * module itself (see CompanyClosingTemplate), so this reuses the existing,
 * unmodified ICompanyGateway/ICompanyGateway#findCompanyById only to check
 * a company's active flag - the same cross-module dependency style Company
 * already uses towards Organization.
 */
@Component
public class CompanyClosingTemplateGatewayImp implements ICompanyClosingTemplateGateway {

    private final CompanyClosingTemplateJpaRepository companyClosingTemplateJpaRepository;
    private final ClosingTemplateJpaRepository closingTemplateJpaRepository;
    private final ICompanyGateway companyGateway;

    public CompanyClosingTemplateGatewayImp(
            CompanyClosingTemplateJpaRepository companyClosingTemplateJpaRepository,
            ClosingTemplateJpaRepository closingTemplateJpaRepository,
            ICompanyGateway companyGateway
    ) {
        this.companyClosingTemplateJpaRepository = companyClosingTemplateJpaRepository;
        this.closingTemplateJpaRepository = closingTemplateJpaRepository;
        this.companyGateway = companyGateway;
    }

    @Override
    public CompanyClosingTemplate assign(Long companyId, Long closingTemplateId) {
        ClosingTemplateEntity closingTemplateEntity = closingTemplateJpaRepository.findById(closingTemplateId)
                .orElseThrow(() -> new ClosingTemplateNotFoundException(closingTemplateId));

        Long existingId = companyClosingTemplateJpaRepository.findByCompanyId(companyId)
                .map(CompanyClosingTemplateEntity::getId)
                .orElse(null);

        CompanyClosingTemplateEntity entity = new CompanyClosingTemplateEntity(existingId, companyId, closingTemplateEntity);
        return CompanyClosingTemplateMapper.toDomain(companyClosingTemplateJpaRepository.save(entity));
    }

    @Override
    public Optional<CompanyClosingTemplate> findByCompanyId(Long companyId) {
        return companyClosingTemplateJpaRepository.findByCompanyId(companyId).map(CompanyClosingTemplateMapper::toDomain);
    }

    @Override
    public List<CompanyClosingTemplateDTO> findCompaniesWithActiveClosingTemplate() {
        return companyClosingTemplateJpaRepository.findAllWithActiveClosingTemplate().stream()
                .filter(mapping -> companyGateway.findCompanyById(mapping.getCompanyId()).map(Company::isActive).orElse(false))
                .map(mapping -> new CompanyClosingTemplateDTO(mapping.getCompanyId(), mapping.getClosingTemplate().getId()))
                .toList();
    }
}
