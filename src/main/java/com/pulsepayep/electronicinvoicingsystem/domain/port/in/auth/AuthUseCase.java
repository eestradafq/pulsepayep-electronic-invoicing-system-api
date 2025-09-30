package com.pulsepayep.electronicinvoicingsystem.domain.port.in.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.User;

public interface AuthUseCase {
  User authenticate(String username, String password);

  User register(User user, String plainPassword);

  String generateAccessToken(User user);

  String createRefreshToken(Long userId);

  String refreshAccessToken(String refreshToken);

  String logout(String username);
}
