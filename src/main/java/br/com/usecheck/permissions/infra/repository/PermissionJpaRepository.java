package br.com.usecheck.permissions.infra.repository;

import br.com.usecheck.permissions.infra.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionJpaRepository extends JpaRepository<PermissionEntity, Long> {
}
