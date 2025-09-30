package com.pulsepayep.electronicinvoicingsystem.domain.port.out.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.RefreshToken;
import java.util.Optional;

public interface RefreshTokenRepositoryPort {
  Optional<RefreshToken> findByToken(String token);

  void save(RefreshToken refreshToken);

  void delete(RefreshToken refreshToken);

  void deleteByUserId(Long userId);
}
