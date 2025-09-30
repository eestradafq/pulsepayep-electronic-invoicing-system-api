package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository.auth;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.UserRoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRoleRepository extends JpaRepository<UserRoleEntity, Long> {}
