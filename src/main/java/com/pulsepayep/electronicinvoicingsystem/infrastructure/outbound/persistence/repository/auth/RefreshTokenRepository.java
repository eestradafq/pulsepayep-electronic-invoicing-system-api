package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository.auth;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.RefreshTokenEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, Long> {
  Optional<RefreshTokenEntity> findByToken(String token);

  void deleteByUserId(Long userId);
}
