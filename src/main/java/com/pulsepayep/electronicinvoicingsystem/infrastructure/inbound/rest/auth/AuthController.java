package com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.rest.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.LoginTooManyAttemptsException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.PasswordAndConfirmNotMatchException;
import com.pulsepayep.electronicinvoicingsystem.domain.exception.auth.RefreshTokenTooManyAttemptsException;
import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.User;
import com.pulsepayep.electronicinvoicingsystem.domain.port.in.auth.AuthUseCase;
import com.pulsepayep.electronicinvoicingsystem.domain.util.ConstantUtils;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto.LoginRequestDto;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto.LoginResponseDto;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto.LogoutResponseDto;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto.RefreshTokenRequestDto;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto.RefreshTokenResponseDto;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto.RegisterRequestDto;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto.RegisterResponseDto;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto.UserLogin;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.mapper.AuthInitMapper;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.security.JwtTokenProvider;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.security.LoginRateLimiter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
  private final AuthUseCase authUseCase;
  private final JwtTokenProvider jwtTokenProvider;
  private final LoginRateLimiter loginRateLimiter;
  private final AuthInitMapper authInitMapper;

  @PostMapping("/register")
  public RegisterResponseDto register(@Valid @RequestBody RegisterRequestDto registerRequestDto) {
    if (!registerRequestDto.password().equals(registerRequestDto.confirmPassword())) {
      throw new PasswordAndConfirmNotMatchException();
    }

    User user = this.authInitMapper.toUser(registerRequestDto);
    User registeredUser = this.authUseCase.register(user, registerRequestDto.password());

    return this.authInitMapper.toRegisterResponse(registeredUser);
  }

  @PostMapping("/login")
  public LoginResponseDto login(
      @Valid @RequestBody LoginRequestDto request, HttpServletRequest httpRequest) {
    String key = "login:" + request.username() + ":" + httpRequest.getRemoteAddr();

    if (this.loginRateLimiter.isBlocked(key)) {
      throw new LoginTooManyAttemptsException();
    }

    User authenticatedUser = this.authUseCase.authenticate(request.username(), request.password());
    String accessToken = this.authUseCase.generateAccessToken(authenticatedUser);
    String refreshToken = this.authUseCase.createRefreshToken(authenticatedUser.getId());

    UserLogin userLogin = this.authInitMapper.toUserLogin(authenticatedUser);

    return new LoginResponseDto(
        accessToken,
        refreshToken,
        ConstantUtils.TOKEN_TYPE,
        this.jwtTokenProvider.getAccessTokenExpirationInMinutes() * 60,
        userLogin);
  }

  @PostMapping("/refresh")
  public RefreshTokenResponseDto refreshToken(
      @Valid @RequestBody RefreshTokenRequestDto refreshTokenRequestDto,
      HttpServletRequest httpRequest) {
    String key = "refresh:" + httpRequest.getRemoteAddr();

    if (this.loginRateLimiter.isBlocked(key)) {
      throw new RefreshTokenTooManyAttemptsException();
    }

    String newAccessToken =
        this.authUseCase.refreshAccessToken(refreshTokenRequestDto.refreshToken());

    return new RefreshTokenResponseDto(
        newAccessToken,
        ConstantUtils.TOKEN_TYPE,
        this.jwtTokenProvider.getAccessTokenExpirationInMinutes() * 60);
  }

  @PostMapping("/logout")
  public LogoutResponseDto logout(Authentication authentication) {
    String message =
        Optional.ofNullable(authentication)
            .filter(Authentication::isAuthenticated)
            .filter(auth -> !(auth instanceof AnonymousAuthenticationToken))
            .map(Authentication::getName)
            .map(this.authUseCase::logout)
            .orElse("Logout successful. Tokens cleared client-side.");

    return new LogoutResponseDto(
        message,
        "CLEAR_BROWSER_TOKENS",
        "Remove stored JWT tokens from the browser (localStorage, sessionStorage, or cookies) "
            + "and stop sending the Authorization header on future requests.",
        this.jwtTokenProvider.getAccessTokenExpirationInMinutes());
  }
}
