package br.com.usecheck.closings.core.usecase;

import br.com.usecheck.closings.core.dto.CompanyClosingTemplateDTO;
import br.com.usecheck.closings.core.gateway.ICompanyClosingTemplateGateway;

import java.util.Optional;

public class GetCompanyClosingTemplateUseCase {

    private final ICompanyClosingTemplateGateway companyClosingTemplateGateway;

    public GetCompanyClosingTemplateUseCase(ICompanyClosingTemplateGateway companyClosingTemplateGateway) {
        this.companyClosingTemplateGateway = companyClosingTemplateGateway;
    }

    public Optional<CompanyClosingTemplateDTO> execute(Long companyId) {
        return companyClosingTemplateGateway.findByCompanyId(companyId)
                .map(assignment -> new CompanyClosingTemplateDTO(assignment.getCompanyId(), assignment.getClosingTemplateId()));
    }
}
