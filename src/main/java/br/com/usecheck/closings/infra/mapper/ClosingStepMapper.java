package br.com.usecheck.closings.infra.mapper;

import br.com.usecheck.closings.core.domain.ClosingStep;
import br.com.usecheck.closings.infra.entity.ClosingEntity;
import br.com.usecheck.closings.infra.entity.ClosingStepEntity;

public class ClosingStepMapper {

    public static ClosingStepEntity toEntity(ClosingStep closingStep, ClosingEntity closingEntity) {
        return new ClosingStepEntity(
                closingStep.getId(),
                closingEntity,
                closingStep.getTaxObligationId(),
                closingStep.getObligationNameSnapshot(),
                closingStep.isMandatory(),
                closingStep.isCompleted(),
                closingStep.getCompletionDate(),
                closingStep.getCompletedByUserId()
        );
    }

    public static ClosingStep toDomain(ClosingStepEntity entity) {
        return ClosingStep.toRestore(
                entity.getId(),
                entity.getClosing().getId(),
                entity.getTaxObligationId(),
                entity.getObligationNameSnapshot(),
                entity.isMandatory(),
                entity.isCompleted(),
                entity.getCompletionDate(),
                entity.getCompletedByUserId()
        );
    }
}
