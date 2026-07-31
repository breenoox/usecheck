package br.com.usecheck.closings.infra.repository;

import br.com.usecheck.closings.infra.entity.ClosingStepEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClosingStepJpaRepository extends JpaRepository<ClosingStepEntity, Long> {
    List<ClosingStepEntity> findByClosing_Id(Long closingId);
}
