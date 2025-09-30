package com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto;

public record RefreshTokenResponseDto(String accessToken, String tokenType, Long expiresIn) {}
