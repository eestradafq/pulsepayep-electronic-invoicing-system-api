package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository.auth;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.RoleEntity;
import java.util.Optional;
import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
  Optional<RoleEntity> findByName(String name);

  @Query(
      "SELECT r FROM RoleEntity r WHERE r.id IN (SELECT ur.roleId FROM UserRoleEntity ur WHERE ur.userId = :userId)")
  Set<RoleEntity> findByUserId(@Param("userId") Long userId);
}
