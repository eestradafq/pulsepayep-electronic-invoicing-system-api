package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository.auth;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.PermissionEntity;
import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PermissionRepository extends JpaRepository<PermissionEntity, Long> {
  @Query(
      "SELECT p FROM PermissionEntity p WHERE p.id IN (SELECT rp.permissionId FROM RolePermissionEntity rp WHERE rp.roleId = :roleId)")
  Set<PermissionEntity> findByRoleId(@Param("roleId") Long roleId);
}
