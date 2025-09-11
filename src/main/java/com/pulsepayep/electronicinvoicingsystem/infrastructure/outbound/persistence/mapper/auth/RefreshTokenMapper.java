package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.mapper.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.RefreshToken;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.RefreshTokenEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RefreshTokenMapper {
  RefreshToken toRefreshToken(RefreshTokenEntity entity);

  RefreshTokenEntity toRefreshTokenEntity(RefreshToken domain);
}
