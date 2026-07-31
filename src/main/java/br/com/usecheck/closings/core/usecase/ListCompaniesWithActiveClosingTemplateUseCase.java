package br.com.usecheck.closings.core.usecase;

import br.com.usecheck.closings.core.dto.CompanyClosingTemplateDTO;
import br.com.usecheck.closings.core.gateway.ICompanyClosingTemplateGateway;

import java.util.List;

public class ListCompaniesWithActiveClosingTemplateUseCase {

    private final ICompanyClosingTemplateGateway companyClosingTemplateGateway;

    public ListCompaniesWithActiveClosingTemplateUseCase(ICompanyClosingTemplateGateway companyClosingTemplateGateway) {
        this.companyClosingTemplateGateway = companyClosingTemplateGateway;
    }

    public List<CompanyClosingTemplateDTO> execute() {
        return companyClosingTemplateGateway.findCompaniesWithActiveClosingTemplate();
    }
}
