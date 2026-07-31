package br.com.usecheck.closings.core.usecase;

import br.com.usecheck.closings.core.domain.Closing;
import br.com.usecheck.closings.core.domain.ClosingStatus;
import br.com.usecheck.closings.core.domain.ClosingStep;
import br.com.usecheck.closings.core.domain.TaxObligation;
import br.com.usecheck.closings.core.exception.ClosingAlreadyCompletedException;
import br.com.usecheck.closings.core.exception.ClosingNotFoundException;
import br.com.usecheck.closings.core.exception.TaxObligationNotFoundException;
import br.com.usecheck.closings.core.gateway.IClosingGateway;
import br.com.usecheck.closings.core.gateway.IClosingStepGateway;
import br.com.usecheck.closings.core.gateway.ITaxObligationGateway;

/**
 * Adds a one-off step to an already generated Closing - e.g. an extra
 * obligation that only applies to that specific reference month and is not
 * part of the company's recurring ClosingTemplate.
 */
public class AddExtraClosingStepUseCase {

    private final IClosingGateway closingGateway;
    private final ITaxObligationGateway taxObligationGateway;
    private final IClosingStepGateway closingStepGateway;

    public AddExtraClosingStepUseCase(
            IClosingGateway closingGateway,
            ITaxObligationGateway taxObligationGateway,
            IClosingStepGateway closingStepGateway
    ) {
        this.closingGateway = closingGateway;
        this.taxObligationGateway = taxObligationGateway;
        this.closingStepGateway = closingStepGateway;
    }

    public ClosingStep execute(Long closingId, Long taxObligationId) {
        Closing closing = closingGateway.findById(closingId)
                .orElseThrow(() -> new ClosingNotFoundException(closingId));

        if (closing.getStatus() == ClosingStatus.COMPLETED) {
            throw new ClosingAlreadyCompletedException(closingId);
        }

        TaxObligation obligation = taxObligationGateway.findById(taxObligationId)
                .orElseThrow(() -> new TaxObligationNotFoundException(taxObligationId));

        ClosingStep newStep = ClosingStep.newExtraStep(closing.getId(), obligation.getId(), obligation.getName());
        return closingStepGateway.save(newStep);
    }
}
