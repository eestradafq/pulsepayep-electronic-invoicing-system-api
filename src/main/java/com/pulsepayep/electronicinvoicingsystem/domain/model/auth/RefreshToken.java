package com.pulsepayep.electronicinvoicingsystem.domain.model.auth;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RefreshToken {
  private Long id;
  private Long userId;
  private String token;
  private LocalDateTime expiryDate;
  private Boolean revoked;
}
