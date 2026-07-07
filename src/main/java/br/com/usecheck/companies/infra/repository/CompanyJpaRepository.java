package br.com.usecheck.companies.infra.repository;

import br.com.usecheck.companies.infra.entity.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyJpaRepository extends JpaRepository<CompanyEntity, Long> {
    boolean existsByCnpj(String cnpj);
}
