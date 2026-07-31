package br.com.usecheck.closings.infra.repository;

import br.com.usecheck.closings.infra.entity.TaxObligationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaxObligationJpaRepository extends JpaRepository<TaxObligationEntity, Long> {
}
