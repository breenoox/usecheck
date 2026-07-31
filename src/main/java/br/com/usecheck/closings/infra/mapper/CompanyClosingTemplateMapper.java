package br.com.usecheck.closings.infra.mapper;

import br.com.usecheck.closings.core.domain.CompanyClosingTemplate;
import br.com.usecheck.closings.infra.entity.CompanyClosingTemplateEntity;

public class CompanyClosingTemplateMapper {

    public static CompanyClosingTemplate toDomain(CompanyClosingTemplateEntity entity) {
        return CompanyClosingTemplate.toRestore(
                entity.getId(),
                entity.getCompanyId(),
                entity.getClosingTemplate().getId()
        );
    }
}
