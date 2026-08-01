package br.com.usecheck.closings.infra.config;

import br.com.usecheck.closings.core.gateway.IClosingGateway;
import br.com.usecheck.closings.core.gateway.IClosingStepGateway;
import br.com.usecheck.closings.core.gateway.IClosingTemplateGateway;
import br.com.usecheck.closings.core.gateway.IClosingTemplateStepGateway;
import br.com.usecheck.closings.core.gateway.ICompanyClosingTemplateGateway;
import br.com.usecheck.closings.core.gateway.ITaxObligationGateway;
import br.com.usecheck.closings.core.usecase.*;
import br.com.usecheck.companies.core.gateway.ICompanyGateway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ClosingsBeanConfiguration {

    @Bean
    public ListCompaniesWithActiveClosingTemplateUseCase listCompaniesWithActiveClosingTemplateUseCase(
            ICompanyClosingTemplateGateway companyClosingTemplateGateway
    ) {
        return new ListCompaniesWithActiveClosingTemplateUseCase(companyClosingTemplateGateway);
    }

    @Bean
    public GenerateClosingUseCase generateClosingUseCase(
            IClosingGateway closingGateway,
            IClosingTemplateGateway closingTemplateGateway,
            IClosingTemplateStepGateway closingTemplateStepGateway,
            IClosingStepGateway closingStepGateway
    ) {
        return new GenerateClosingUseCase(closingGateway, closingTemplateGateway, closingTemplateStepGateway, closingStepGateway);
    }

    @Bean
    public CompleteClosingStepUseCase completeClosingStepUseCase(
            IClosingStepGateway closingStepGateway,
            IClosingGateway closingGateway
    ) {
        return new CompleteClosingStepUseCase(closingStepGateway, closingGateway);
    }

    @Bean
    public CreateClosingTemplateUseCase createClosingTemplateUseCase(IClosingTemplateGateway closingTemplateGateway) {
        return new CreateClosingTemplateUseCase(closingTemplateGateway);
    }

    @Bean
    public AddClosingTemplateStepUseCase addClosingTemplateStepUseCase(IClosingTemplateStepGateway closingTemplateStepGateway) {
        return new AddClosingTemplateStepUseCase(closingTemplateStepGateway);
    }

    @Bean
    public ListClosingTemplateStepsUseCase listClosingTemplateStepsUseCase(IClosingTemplateStepGateway closingTemplateStepGateway) {
        return new ListClosingTemplateStepsUseCase(closingTemplateStepGateway);
    }

    @Bean
    public ListTaxObligationsUseCase listTaxObligationsUseCase(ITaxObligationGateway taxObligationGateway) {
        return new ListTaxObligationsUseCase(taxObligationGateway);
    }

    @Bean
    public AssignClosingTemplateToCompanyUseCase assignClosingTemplateToCompanyUseCase(
            ICompanyGateway companyGateway,
            IClosingTemplateGateway closingTemplateGateway,
            ICompanyClosingTemplateGateway companyClosingTemplateGateway
    ) {
        return new AssignClosingTemplateToCompanyUseCase(companyGateway, closingTemplateGateway, companyClosingTemplateGateway);
    }

    @Bean
    public GetCompanyClosingTemplateUseCase getCompanyClosingTemplateUseCase(
            ICompanyClosingTemplateGateway companyClosingTemplateGateway
    ) {
        return new GetCompanyClosingTemplateUseCase(companyClosingTemplateGateway);
    }

    @Bean
    public AddExtraClosingStepUseCase addExtraClosingStepUseCase(
            IClosingGateway closingGateway,
            ITaxObligationGateway taxObligationGateway,
            IClosingStepGateway closingStepGateway
    ) {
        return new AddExtraClosingStepUseCase(closingGateway, taxObligationGateway, closingStepGateway);
    }

    @Bean
    public GetClosingDetailsUseCase getClosingDetailsUseCase(
            IClosingGateway closingGateway,
            IClosingStepGateway closingStepGateway
    ) {
        return new GetClosingDetailsUseCase(closingGateway, closingStepGateway);
    }

    @Bean
    public ListClosingTemplatesUseCase listClosingTemplatesUseCase(IClosingTemplateGateway closingTemplateGateway) {
        return new ListClosingTemplatesUseCase(closingTemplateGateway);
    }
}
