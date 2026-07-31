package br.com.usecheck.closings.core.usecase;

import br.com.usecheck.closings.core.domain.ClosingStep;
import br.com.usecheck.closings.core.exception.ClosingStepNotFoundException;
import br.com.usecheck.closings.core.gateway.IClosingGateway;
import br.com.usecheck.closings.core.gateway.IClosingStepGateway;
import org.springframework.transaction.annotation.Transactional;

public class CompleteClosingStepUseCase {

    private final IClosingStepGateway closingStepGateway;
    private final IClosingGateway closingGateway;

    public CompleteClosingStepUseCase(
            IClosingStepGateway closingStepGateway,
            IClosingGateway closingGateway
    ) {
        this.closingStepGateway = closingStepGateway;
        this.closingGateway = closingGateway;
    }

    @Transactional
    public ClosingStep execute(Long closingStepId, Long completedByUserId) {
        ClosingStep closingStep = closingStepGateway.findById(closingStepId)
                .orElseThrow(() -> new ClosingStepNotFoundException(closingStepId));

        closingStep.complete(completedByUserId);
        ClosingStep completedClosingStep = closingStepGateway.save(closingStep);

        closingGateway.updateStatusAfterStepCompletion(closingStep.getClosingId());

        return completedClosingStep;
    }
}
