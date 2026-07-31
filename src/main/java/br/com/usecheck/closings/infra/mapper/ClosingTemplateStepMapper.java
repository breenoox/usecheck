package br.com.usecheck.closings.infra.mapper;

import br.com.usecheck.closings.core.dto.ClosingTemplateStepWithObligationDTO;
import br.com.usecheck.closings.infra.entity.ClosingTemplateStepEntity;

public class ClosingTemplateStepMapper {

    public static ClosingTemplateStepWithObligationDTO toClosingTemplateStepWithObligationDTO(ClosingTemplateStepEntity entity) {
        return new ClosingTemplateStepWithObligationDTO(
                entity.getId(),
                entity.getTaxObligation().getId(),
                entity.getTaxObligation().getName(),
                entity.getPriority()
        );
    }
}
