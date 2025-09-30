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
@Table(name = "company")
public class CompanyEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String tradeName;
  private String businessName;
  private String ruc;
  private String addressLine;
  private String ubigeoCode;
  private String department;
  private String province;
  private String district;
  private String phoneNumber;
  private String email;
  private String websiteUrl;
  private String sunatOperationMode;
  private String sunatSendingType;
  private String logo;
  private String logoMimeType;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
  private Boolean isActive;
}
