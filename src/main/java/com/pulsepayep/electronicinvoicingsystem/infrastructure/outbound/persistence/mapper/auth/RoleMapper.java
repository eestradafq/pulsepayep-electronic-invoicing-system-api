package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.mapper.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.Role;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.RoleEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {
  Role toRole(RoleEntity entity);
}
