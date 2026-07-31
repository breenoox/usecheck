package br.com.usecheck.closings.infra.mapper;

import br.com.usecheck.closings.core.domain.Closing;
import br.com.usecheck.closings.infra.entity.ClosingEntity;

public class ClosingMapper {

    public static ClosingEntity toEntity(Closing closing) {
        return new ClosingEntity(
                closing.getId(),
                closing.getCompanyId(),
                closing.getClosingTemplateId(),
                closing.getReferenceMonth(),
                closing.getStatus()
        );
    }

    public static Closing toDomain(ClosingEntity entity) {
        return Closing.toRestore(
                entity.getId(),
                entity.getCompanyId(),
                entity.getClosingTemplateId(),
                entity.getReferenceMonth(),
                entity.getStatus()
        );
    }
}
