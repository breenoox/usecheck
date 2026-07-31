package br.com.usecheck.closings.core.usecase;

import br.com.usecheck.closings.core.dto.output.OutputTaxObligationDTO;
import br.com.usecheck.closings.core.gateway.ITaxObligationGateway;

import java.util.List;

public class ListTaxObligationsUseCase {

    private final ITaxObligationGateway taxObligationGateway;

    public ListTaxObligationsUseCase(ITaxObligationGateway taxObligationGateway) {
        this.taxObligationGateway = taxObligationGateway;
    }

    public List<OutputTaxObligationDTO> execute() {
        return taxObligationGateway.findAll().stream()
                .map(obligation -> new OutputTaxObligationDTO(obligation.getId(), obligation.getName(), obligation.getScope()))
                .toList();
    }
}
