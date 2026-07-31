package br.com.usecheck.closings.core.usecase;

import br.com.usecheck.closings.core.domain.Closing;
import br.com.usecheck.closings.core.domain.ClosingStep;
import br.com.usecheck.closings.core.dto.output.ClosingDetailsOutputDTO;
import br.com.usecheck.closings.core.exception.ClosingNotFoundException;
import br.com.usecheck.closings.core.gateway.IClosingGateway;
import br.com.usecheck.closings.core.gateway.IClosingStepGateway;

public class GetClosingDetailsUseCase {

    private final IClosingGateway closingGateway;
    private final IClosingStepGateway closingStepGateway;

    public GetClosingDetailsUseCase(
            IClosingGateway closingGateway,
            IClosingStepGateway closingStepGateway
    ) {
        this.closingGateway = closingGateway;
        this.closingStepGateway = closingStepGateway;
    }

    public ClosingDetailsOutputDTO execute(Long companyId, String referenceMonth) {
        Closing closing = closingGateway.findByCompanyIdAndReferenceMonth(companyId, referenceMonth)
                .orElseThrow(() -> new ClosingNotFoundException(companyId, referenceMonth));

        var steps = closingStepGateway.findByClosingId(closing.getId()).stream()
                .map(ClosingStep::toOutput)
                .toList();

        return new ClosingDetailsOutputDTO(
                closing.getId(),
                closing.getCompanyId(),
                closing.getClosingTemplateId(),
                closing.getReferenceMonth(),
                closing.getStatus(),
                steps
        );
    }
}
