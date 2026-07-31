package br.com.usecheck.closings.infra.mapper;

import br.com.usecheck.closings.core.domain.TaxObligation;
import br.com.usecheck.closings.infra.entity.TaxObligationEntity;

public class TaxObligationMapper {

    public static TaxObligation toDomain(TaxObligationEntity entity) {
        return TaxObligation.toRestore(entity.getId(), entity.getName(), entity.getScope());
    }
}
