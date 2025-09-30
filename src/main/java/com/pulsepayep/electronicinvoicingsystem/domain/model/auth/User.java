package com.pulsepayep.electronicinvoicingsystem.domain.model.auth;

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
public class User {
  private Long id;
  private String firstName;
  private String lastName;
  private String username;
  private String email;
  private String phoneNumber;
  private String profileImage;
  private String documentType;
  private String documentNumber;
  private String passwordHash;
  private Boolean isAccountNonExpired;
  private Boolean isAccountNonLocked;
  private Boolean isCredentialsNonExpired;
  private Boolean isEnabled;
  private Boolean isActive;
  private List<Role> roles;
}
