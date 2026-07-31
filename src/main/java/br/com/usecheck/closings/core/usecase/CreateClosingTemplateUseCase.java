package br.com.usecheck.closings.core.usecase;

import br.com.usecheck.closings.core.domain.ClosingTemplate;
import br.com.usecheck.closings.core.dto.input.CreateClosingTemplateDTO;
import br.com.usecheck.closings.core.dto.output.OutputClosingTemplateDTO;
import br.com.usecheck.closings.core.gateway.IClosingTemplateGateway;

public class CreateClosingTemplateUseCase {

    private final IClosingTemplateGateway closingTemplateGateway;

    public CreateClosingTemplateUseCase(IClosingTemplateGateway closingTemplateGateway) {
        this.closingTemplateGateway = closingTemplateGateway;
    }

    public OutputClosingTemplateDTO execute(CreateClosingTemplateDTO dto) {
        ClosingTemplate createdTemplate = closingTemplateGateway.save(
                ClosingTemplate.newTemplate(dto.organizationId(), dto.name())
        );

        return new OutputClosingTemplateDTO(
                createdTemplate.getId(),
                createdTemplate.getOrganizationId(),
                createdTemplate.getName(),
                createdTemplate.isActive()
        );
    }
}
