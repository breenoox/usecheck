package br.com.usecheck.closings.core.usecase;

import br.com.usecheck.closings.core.domain.CompanyClosingTemplate;
import br.com.usecheck.closings.core.dto.CompanyClosingTemplateDTO;
import br.com.usecheck.closings.core.exception.ClosingTemplateNotFoundException;
import br.com.usecheck.closings.core.exception.CompanyNotExistException;
import br.com.usecheck.closings.core.gateway.IClosingTemplateGateway;
import br.com.usecheck.closings.core.gateway.ICompanyClosingTemplateGateway;
import br.com.usecheck.companies.core.gateway.ICompanyGateway;

public class AssignClosingTemplateToCompanyUseCase {

    private final ICompanyGateway companyGateway;
    private final IClosingTemplateGateway closingTemplateGateway;
    private final ICompanyClosingTemplateGateway companyClosingTemplateGateway;

    public AssignClosingTemplateToCompanyUseCase(
            ICompanyGateway companyGateway,
            IClosingTemplateGateway closingTemplateGateway,
            ICompanyClosingTemplateGateway companyClosingTemplateGateway
    ) {
        this.companyGateway = companyGateway;
        this.closingTemplateGateway = closingTemplateGateway;
        this.companyClosingTemplateGateway = companyClosingTemplateGateway;
    }

    public CompanyClosingTemplateDTO execute(Long companyId, Long closingTemplateId) {
        if (companyGateway.findCompanyById(companyId).isEmpty()) {
            throw new CompanyNotExistException(companyId);
        }

        if (closingTemplateGateway.findById(closingTemplateId).isEmpty()) {
            throw new ClosingTemplateNotFoundException(closingTemplateId);
        }

        CompanyClosingTemplate assignment = companyClosingTemplateGateway.assign(companyId, closingTemplateId);
        return new CompanyClosingTemplateDTO(assignment.getCompanyId(), assignment.getClosingTemplateId());
    }
}
