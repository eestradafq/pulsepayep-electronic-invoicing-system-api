package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.adapter.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.RefreshToken;
import com.pulsepayep.electronicinvoicingsystem.domain.port.out.auth.RefreshTokenRepositoryPort;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.RefreshTokenEntity;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.mapper.auth.RefreshTokenMapper;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository.auth.RefreshTokenRepository;
import java.time.LocalDateTime;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RefreshTokenAdapter implements RefreshTokenRepositoryPort {
  @Value("${app.jwt.refresh-token-expiration}")
  private long refreshTokenExpiration;

  private final RefreshTokenRepository refreshTokenRepository;
  private final RefreshTokenMapper refreshTokenMapper;

  @Override
  public Optional<RefreshToken> findByToken(String token) {
    return this.refreshTokenRepository
        .findByToken(token)
        .map(this.refreshTokenMapper::toRefreshToken);
  }

  @Override
  public void save(RefreshToken refreshToken) {
    RefreshTokenEntity refreshToKenEntity =
        this.refreshTokenMapper.toRefreshTokenEntity(refreshToken);
    refreshToKenEntity.setCreatedDate(LocalDateTime.now());
    refreshToKenEntity.setExpiryDate(
        LocalDateTime.now().plusSeconds(this.refreshTokenExpiration / 1000));

    this.refreshTokenRepository.save(refreshToKenEntity);
  }

  @Override
  public void delete(RefreshToken refreshToken) {
    RefreshTokenEntity refreshToKenEntity =
        this.refreshTokenMapper.toRefreshTokenEntity(refreshToken);
    this.refreshTokenRepository.delete(refreshToKenEntity);
  }

  @Override
  public void deleteByUserId(Long userId) {
    this.refreshTokenRepository.deleteByUserId(userId);
  }
}
