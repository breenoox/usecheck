package br.com.usecheck.closings.infra.repository;

import br.com.usecheck.closings.infra.entity.ClosingTemplateStepEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ClosingTemplateStepJpaRepository extends JpaRepository<ClosingTemplateStepEntity, Long> {

    @Query("SELECT s FROM ClosingTemplateStepEntity s " +
            "JOIN FETCH s.taxObligation " +
            "WHERE s.closingTemplate.id = :closingTemplateId " +
            "ORDER BY s.priority ASC")
    List<ClosingTemplateStepEntity> findWithObligationByClosingTemplateId(@Param("closingTemplateId") Long closingTemplateId);
}
