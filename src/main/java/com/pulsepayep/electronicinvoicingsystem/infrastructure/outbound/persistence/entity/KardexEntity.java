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
@Table(name = "kardex")
public class KardexEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long itemId;
  private Long warehouseId;
  private LocalDateTime movementDate;
  private String movementType;
  private String referenceType;
  private Long referenceId;
  private String referenceDocument;
  private BigDecimal quantityIn;
  private BigDecimal quantityOut;
  private BigDecimal unitCost;
  private BigDecimal totalValue;
  private BigDecimal balanceQuantity;
  private BigDecimal averageCost;
  private BigDecimal balanceValue;
  private String batchLot;
  private LocalDate expiryDate;
  private LocalDateTime createdDate;
  private String createdBy;
}
