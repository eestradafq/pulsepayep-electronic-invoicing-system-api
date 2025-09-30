package com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto;

public record LoginResponseDto(
    String accessToken, String refreshToken, String tokenType, Long expiresIn, UserLogin user) {}
