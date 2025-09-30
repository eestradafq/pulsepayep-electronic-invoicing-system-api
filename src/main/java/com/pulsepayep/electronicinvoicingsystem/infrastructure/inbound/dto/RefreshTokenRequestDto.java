package com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto;

import jakarta.validation.constraints.NotBlank;

public record RefreshTokenRequestDto(
    @NotBlank(message = "Refresh token is required") String refreshToken) {}
