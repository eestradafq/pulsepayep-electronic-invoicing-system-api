package com.pulsepayep.electronicinvoicingsystem.infrastructure.config.auth;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "app.jwt")
public class JwtConfig {
  private String secret;
  private Long accessTokenExpiration;
  private Long refreshTokenExpiration;
  private String tokenType;
  private String issuer;
  private String audience;
}
