package br.com.usecheck.closings.core.usecase;

import br.com.usecheck.closings.core.domain.Closing;
import br.com.usecheck.closings.core.domain.ClosingStep;
import br.com.usecheck.closings.core.domain.ClosingTemplate;
import br.com.usecheck.closings.core.dto.ClosingTemplateStepWithObligationDTO;
import br.com.usecheck.closings.core.exception.ClosingTemplateNotFoundException;
import br.com.usecheck.closings.core.exception.InactiveClosingTemplateException;
import br.com.usecheck.closings.core.gateway.IClosingGateway;
import br.com.usecheck.closings.core.gateway.IClosingStepGateway;
import br.com.usecheck.closings.core.gateway.IClosingTemplateGateway;
import br.com.usecheck.closings.core.gateway.IClosingTemplateStepGateway;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class GenerateClosingUseCase {

    private final IClosingGateway closingGateway;
    private final IClosingTemplateGateway closingTemplateGateway;
    private final IClosingTemplateStepGateway closingTemplateStepGateway;
    private final IClosingStepGateway closingStepGateway;

    public GenerateClosingUseCase(
            IClosingGateway closingGateway,
            IClosingTemplateGateway closingTemplateGateway,
            IClosingTemplateStepGateway closingTemplateStepGateway,
            IClosingStepGateway closingStepGateway
    ) {
        this.closingGateway = closingGateway;
        this.closingTemplateGateway = closingTemplateGateway;
        this.closingTemplateStepGateway = closingTemplateStepGateway;
        this.closingStepGateway = closingStepGateway;
    }

    @Transactional
    public void execute(Long companyId, Long closingTemplateId, String referenceMonth) {
        if (closingGateway.existsByCompanyIdAndReferenceMonth(companyId, referenceMonth)) {
            return;
        }

        ClosingTemplate closingTemplate = closingTemplateGateway.findById(closingTemplateId)
                .orElseThrow(() -> new ClosingTemplateNotFoundException(closingTemplateId));

        if (!closingTemplate.isActive()) {
            throw new InactiveClosingTemplateException(closingTemplateId);
        }

        Closing createdClosing = closingGateway.save(Closing.newClosing(companyId, closingTemplateId, referenceMonth));

        List<ClosingTemplateStepWithObligationDTO> templateSteps =
                closingTemplateStepGateway.listWithObligationByClosingTemplateId(closingTemplateId);

        List<ClosingStep> closingSteps = templateSteps.stream()
                .map(templateStep -> ClosingStep.newMandatoryStep(
                        createdClosing.getId(),
                        templateStep.taxObligationId(),
                        templateStep.obligationName()
                ))
                .toList();

        closingStepGateway.saveAll(closingSteps);
    }
}
