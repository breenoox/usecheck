package br.com.usecheck.closings.core.gateway;

import br.com.usecheck.closings.core.domain.TaxObligation;

import java.util.List;
import java.util.Optional;

public interface ITaxObligationGateway {
    Optional<TaxObligation> findById(Long id);
    List<TaxObligation> findAll();
}
