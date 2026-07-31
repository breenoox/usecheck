package br.com.usecheck.closings.infra.repository;

import br.com.usecheck.closings.infra.entity.CompanyClosingTemplateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CompanyClosingTemplateJpaRepository extends JpaRepository<CompanyClosingTemplateEntity, Long> {

    Optional<CompanyClosingTemplateEntity> findByCompanyId(Long companyId);

    @Query("SELECT m FROM CompanyClosingTemplateEntity m JOIN FETCH m.closingTemplate ct WHERE ct.active = true")
    List<CompanyClosingTemplateEntity> findAllWithActiveClosingTemplate();
}
