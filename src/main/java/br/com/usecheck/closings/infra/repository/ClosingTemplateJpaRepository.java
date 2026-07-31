package br.com.usecheck.closings.infra.repository;

import br.com.usecheck.closings.infra.entity.ClosingTemplateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClosingTemplateJpaRepository extends JpaRepository<ClosingTemplateEntity, Long> {
}
