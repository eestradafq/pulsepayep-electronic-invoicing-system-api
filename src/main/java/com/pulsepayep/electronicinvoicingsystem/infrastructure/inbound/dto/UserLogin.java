package com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.Role;
import java.util.List;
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
public class UserLogin {
  private Long id;
  private String firstName;
  private String lastName;
  private String username;
  private String email;
  private String phoneNumber;
  private String profileImage;
  private String documentType;
  private String documentNumber;
  private Boolean isEnabled;
  private Boolean isActive;
  private List<Role> roles;
}
