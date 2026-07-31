package br.com.usecheck.closings.core.gateway;

import br.com.usecheck.closings.core.dto.ClosingTemplateStepWithObligationDTO;

import java.util.List;

public interface IClosingTemplateStepGateway {
    ClosingTemplateStepWithObligationDTO add(Long closingTemplateId, Long taxObligationId, int priority);
    List<ClosingTemplateStepWithObligationDTO> listWithObligationByClosingTemplateId(Long closingTemplateId);
}
