package br.com.usecheck.companies.core.usecase;

import br.com.usecheck.companies.core.gateway.ICompanyGateway;

public class DeleteCompanyUseCase {

    private final ICompanyGateway companyGateway;

    public DeleteCompanyUseCase(ICompanyGateway companyGateway) {
        this.companyGateway = companyGateway;
    }

    public void execute(Long id) {
        companyGateway.deleteById(id);
    }
}
