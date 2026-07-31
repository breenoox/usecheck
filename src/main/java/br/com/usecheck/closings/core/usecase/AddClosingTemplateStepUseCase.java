package br.com.usecheck.closings.core.usecase;

import br.com.usecheck.closings.core.dto.ClosingTemplateStepWithObligationDTO;
import br.com.usecheck.closings.core.gateway.IClosingTemplateStepGateway;

public class AddClosingTemplateStepUseCase {

    private final IClosingTemplateStepGateway closingTemplateStepGateway;

    public AddClosingTemplateStepUseCase(IClosingTemplateStepGateway closingTemplateStepGateway) {
        this.closingTemplateStepGateway = closingTemplateStepGateway;
    }

    public ClosingTemplateStepWithObligationDTO execute(Long closingTemplateId, Long taxObligationId, int priority) {
        return closingTemplateStepGateway.add(closingTemplateId, taxObligationId, priority);
    }
}
