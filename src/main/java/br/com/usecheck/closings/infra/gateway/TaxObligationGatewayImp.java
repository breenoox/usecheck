package br.com.usecheck.closings.infra.gateway;

import br.com.usecheck.closings.core.domain.TaxObligation;
import br.com.usecheck.closings.core.gateway.ITaxObligationGateway;
import br.com.usecheck.closings.infra.mapper.TaxObligationMapper;
import br.com.usecheck.closings.infra.repository.TaxObligationJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TaxObligationGatewayImp implements ITaxObligationGateway {

    private final TaxObligationJpaRepository taxObligationJpaRepository;

    public TaxObligationGatewayImp(TaxObligationJpaRepository taxObligationJpaRepository) {
        this.taxObligationJpaRepository = taxObligationJpaRepository;
    }

    @Override
    public Optional<TaxObligation> findById(Long id) {
        return taxObligationJpaRepository.findById(id).map(TaxObligationMapper::toDomain);
    }

    @Override
    public List<TaxObligation> findAll() {
        return taxObligationJpaRepository.findAll().stream().map(TaxObligationMapper::toDomain).toList();
    }
}
