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
@Table(name = "cash_movement")
public class CashMovementEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long cashSessionId;
  private String movementType;
  private String concept;
  private BigDecimal amount;
  private String paymentMethod;
  private String referenceDocumentType;
  private Long referenceDocumentId;
  private String referenceNumber;
  private String beneficiaryName;
  private String description;
  private String receiptImage;
  private BigDecimal previousBalance;
  private BigDecimal newBalance;
  private LocalDateTime movementDate;
  private LocalDateTime createdDate;
  private String createdBy;
}
