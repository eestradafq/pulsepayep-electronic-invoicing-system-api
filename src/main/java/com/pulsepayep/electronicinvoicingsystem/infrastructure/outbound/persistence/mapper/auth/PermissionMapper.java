package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.mapper.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.Permission;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.PermissionEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
  Permission toPermission(PermissionEntity entity);
}
