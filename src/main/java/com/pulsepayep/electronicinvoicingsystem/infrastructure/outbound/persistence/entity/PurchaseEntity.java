package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "purchase")
public class PurchaseEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long companyId;
  private Long supplierId;
  private Long warehouseId;
  private String documentType;
  private String series;
  private String documentNumber;
  private LocalDate purchaseDate;
  private LocalDate dueDate;
  private String currencyCode;
  private BigDecimal exchangeRate;
  private BigDecimal subtotal;
  private BigDecimal igvAmount;
  private BigDecimal iscAmount;
  private BigDecimal icbperAmount;
  private BigDecimal otherTaxesAmount;
  private BigDecimal totalAmount;
  private String purchaseStatus;
  private String paymentStatus;
  private String receptionStatus;
  private String notes;
  private LocalDateTime receivedDate;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
}
