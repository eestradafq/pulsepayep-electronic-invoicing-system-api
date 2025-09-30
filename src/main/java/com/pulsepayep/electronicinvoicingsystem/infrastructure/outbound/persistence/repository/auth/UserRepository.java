package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository.auth;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.UserEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
  Optional<UserEntity> findByUsername(String username);

  boolean existsByUsername(String username);

  boolean existsByEmail(String email);
}
