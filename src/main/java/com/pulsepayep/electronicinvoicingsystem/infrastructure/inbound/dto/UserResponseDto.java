package com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto;

import java.util.List;

public record UserResponseDto(
    Long id,
    String firstName,
    String lastName,
    String username,
    String email,
    String phoneNumber,
    String profileImage,
    String documentType,
    String documentNumber,
    Boolean isEnabled,
    Boolean isActive,
    List<String> roles) {}
