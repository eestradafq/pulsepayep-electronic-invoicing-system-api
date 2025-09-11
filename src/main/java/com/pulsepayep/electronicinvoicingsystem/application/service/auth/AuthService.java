package com.pulsepayep.electronicinvoicingsystem.application.service.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.AccountCredentialsExpiredException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.AccountExpiredException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.AccountInactiveException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.AccountLockedException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.EmailAlreadyExistException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.InvalidOrRevokedRefreshTokenException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.InvalidUsernameOrPasswordException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.RefreshTokenExpiredException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.UserNotFoundException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.UsernameAlreadyExistException;
import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.RefreshToken;
import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.Role;
import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.User;
import com.pulsepayep.electronicinvoicingsystem.domain.port.in.auth.AuthUseCase;
import com.pulsepayep.electronicinvoicingsystem.domain.port.out.auth.RefreshTokenRepositoryPort;
import com.pulsepayep.electronicinvoicingsystem.domain.port.out.auth.RoleRepositoryPort;
import com.pulsepayep.electronicinvoicingsystem.domain.port.out.auth.UserRepositoryPort;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.security.JwtTokenProvider;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService implements AuthUseCase {
  private final UserRepositoryPort userRepositoryPort;
  private final RefreshTokenRepositoryPort refreshTokenRepositoryPort;
  private final RoleRepositoryPort roleRepositoryPort;
  private final JwtTokenProvider jwtTokenProvider;
  private final PasswordEncoder passwordEncoder;

  @Override
  @Transactional(readOnly = true)
  public User authenticate(String username, String password) {
    return this.userRepositoryPort
        .findByUsername(username)
        .filter(user -> this.passwordEncoder.matches(password, user.getPasswordHash()))
        .map(
            user -> {
              if (!user.getIsActive()) {
                throw new AccountInactiveException();
              }

              if (!user.getIsAccountNonExpired()) {
                throw new AccountExpiredException();
              }

              if (!user.getIsAccountNonLocked()) {
                throw new AccountLockedException();
              }

              if (!user.getIsCredentialsNonExpired()) {
                throw new AccountCredentialsExpiredException();
              }

              return user;
            })
        .orElseThrow(InvalidUsernameOrPasswordException::new);
  }

  @Override
  @Transactional
  public User register(User user, String plainPassword) {
    if (this.userRepositoryPort.existsByUsername(user.getUsername())) {
      throw new UsernameAlreadyExistException();
    }

    if (this.userRepositoryPort.existsByEmail(user.getEmail())) {
      throw new EmailAlreadyExistException();
    }

    user.setPasswordHash(this.passwordEncoder.encode(plainPassword));

    user.setIsAccountNonExpired(true);
    user.setIsAccountNonLocked(true);
    user.setIsCredentialsNonExpired(true);
    user.setIsEnabled(true);

    Optional<Role> userRole = this.roleRepositoryPort.findByName("USER");
    userRole.ifPresent(role -> user.setRoles(List.of(role)));

    return this.userRepositoryPort.save(user);
  }

  @Override
  public String generateAccessToken(User user) {
    return this.jwtTokenProvider.generateAccessToken(user);
  }

  @Override
  @Transactional
  public String createRefreshToken(Long userId) {
    this.refreshTokenRepositoryPort.deleteByUserId(userId);

    String uuid = UUID.randomUUID().toString();
    String hashed = hashToken(uuid);

    RefreshToken refreshToken =
        RefreshToken.builder().token(hashed).userId(userId).revoked(false).build();

    this.refreshTokenRepositoryPort.save(refreshToken);

    return uuid;
  }

  @Override
  @Transactional
  public String refreshAccessToken(String refreshToken) {
    String refreshTokenHashed = hashToken(refreshToken);

    return this.refreshTokenRepositoryPort
        .findByToken(refreshTokenHashed)
        .map(
            token -> {
              if (token.getExpiryDate().isBefore(LocalDateTime.now())) {
                this.refreshTokenRepositoryPort.delete(token);
                throw new RefreshTokenExpiredException();
              }

              return token;
            })
        .filter(token -> !token.getRevoked())
        .map(
            token ->
                this.userRepositoryPort
                    .findById(token.getUserId())
                    .orElseThrow(UserNotFoundException::new))
        .map(this.jwtTokenProvider::generateAccessToken)
        .orElseThrow(InvalidOrRevokedRefreshTokenException::new);
  }

  @Override
  @Transactional
  public String logout(String username) {
    this.userRepositoryPort
        .findByUsername(username)
        .ifPresent(user -> this.refreshTokenRepositoryPort.deleteByUserId(user.getId()));

    return "Logout successful. Tokens revoked.";
  }

  private String hashToken(String token) {
    try {
      MessageDigest digest = MessageDigest.getInstance("SHA-256");
      byte[] hash = digest.digest(token.getBytes());
      StringBuilder sb = new StringBuilder();
      for (byte b : hash) {
        sb.append(String.format("%02x", b));
      }
      return sb.toString();
    } catch (NoSuchAlgorithmException e) {
      throw new IllegalStateException("SHA-256 not available", e);
    }
  }
}
