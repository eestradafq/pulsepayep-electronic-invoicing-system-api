package com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.mapper;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.Role;
import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.User;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto.RegisterRequestDto;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto.RegisterResponseDto;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto.UserLogin;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto.UserResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthInitMapper {
  User toUser(RegisterRequestDto registerRequestDto);

  UserResponseDto toUserResponseDto(User user);

  RegisterResponseDto toRegisterResponse(User user);

  UserLogin toUserLogin(User user);

  default String mapRoleToString(Role role) {
    return role.getName();
  }
}
