package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "customer")
public class CustomerEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long companyId;
  private String documentType;
  private String documentNumber;
  private String firstName;
  private String lastName;
  private String businessName;
  private String tradeName;
  private String address;
  private String ubigeoCode;
  private String department;
  private String province;
  private String district;
  private String email;
  private String phoneNumber;
  private String mobileNumber;
  private String customerType;
  private BigDecimal creditLimit;
  private Integer paymentDays;
  private Boolean isActive;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
}
