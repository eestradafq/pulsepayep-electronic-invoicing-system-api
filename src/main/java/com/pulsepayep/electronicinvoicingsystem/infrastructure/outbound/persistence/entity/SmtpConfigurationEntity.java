package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity;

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
@Table(name = "smtp_configuration")
public class SmtpConfigurationEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long companyId;
  private String smtpHost;
  private Integer smtpPort;
  private String smtpUser;
  private String smtpPasswordEncrypted;
  private String encryptionType;
  private String fromEmail;
  private String fromName;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
  private Boolean isActive;
}
