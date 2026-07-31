package br.com.usecheck.closings.infra.mapper;

import br.com.usecheck.closings.core.domain.ClosingTemplate;
import br.com.usecheck.closings.infra.entity.ClosingTemplateEntity;

public class ClosingTemplateMapper {

    public static ClosingTemplateEntity toEntity(ClosingTemplate closingTemplate) {
        return new ClosingTemplateEntity(
                closingTemplate.getId(),
                closingTemplate.getOrganizationId(),
                closingTemplate.getName(),
                closingTemplate.isActive()
        );
    }

    public static ClosingTemplate toDomain(ClosingTemplateEntity entity) {
        return ClosingTemplate.toRestore(
                entity.getId(),
                entity.getOrganizationId(),
                entity.getName(),
                entity.isActive()
        );
    }
}
