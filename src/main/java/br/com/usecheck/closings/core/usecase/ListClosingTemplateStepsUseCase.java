package br.com.usecheck.closings.core.usecase;

import br.com.usecheck.closings.core.dto.ClosingTemplateStepWithObligationDTO;
import br.com.usecheck.closings.core.gateway.IClosingTemplateStepGateway;

import java.util.List;

public class ListClosingTemplateStepsUseCase {

    private final IClosingTemplateStepGateway closingTemplateStepGateway;

    public ListClosingTemplateStepsUseCase(IClosingTemplateStepGateway closingTemplateStepGateway) {
        this.closingTemplateStepGateway = closingTemplateStepGateway;
    }

    public List<ClosingTemplateStepWithObligationDTO> execute(Long closingTemplateId) {
        return closingTemplateStepGateway.listWithObligationByClosingTemplateId(closingTemplateId);
    }
}
