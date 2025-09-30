package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "sunat_configuration")
public class SunatConfigurationEntity {

  @Id private Long id;

  private Long companyId;
  private String ruc;
  private String solUser;
  private String solPasswordEncrypted;
  private String certificatePfx;
  private String certificatePasswordEncrypted;
  private LocalDateTime certificateExpiryDate;
  private String apiServiceUrl;
  private String apiClientIdEncrypted;
  private String apiClientSecretEncrypted;
  private String environment;
  private String pseProvider;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
}
