package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.mapper.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.User;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
  User toUser(UserEntity userEntity);

  @Mapping(target = "createdDate", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "modifiedDate", ignore = true)
  @Mapping(target = "modifiedBy", ignore = true)
  UserEntity toUserEntity(User user);
}
