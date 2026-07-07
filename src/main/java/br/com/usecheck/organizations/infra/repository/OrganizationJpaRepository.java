package br.com.usecheck.organizations.infra.repository;

import br.com.usecheck.organizations.infra.entity.OrganizationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizationJpaRepository extends JpaRepository<OrganizationEntity, Long> {
}
