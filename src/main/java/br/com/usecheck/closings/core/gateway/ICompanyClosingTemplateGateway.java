package br.com.usecheck.closings.core.gateway;

import br.com.usecheck.closings.core.domain.CompanyClosingTemplate;
import br.com.usecheck.closings.core.dto.CompanyClosingTemplateDTO;

import java.util.List;
import java.util.Optional;

public interface ICompanyClosingTemplateGateway {
    CompanyClosingTemplate assign(Long companyId, Long closingTemplateId);
    Optional<CompanyClosingTemplate> findByCompanyId(Long companyId);
    List<CompanyClosingTemplateDTO> findCompaniesWithActiveClosingTemplate();
}
