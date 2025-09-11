package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "\"user\"")
public class UserEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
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
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
}
