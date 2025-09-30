package com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto;

public record LogoutResponseDto(
    String message,
    String action,
    String instructions,
    Long accessTokenExpiresNaturallyInMinutes) {}
