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
@Table(name = "inventory_valuation")
public class InventoryValuationEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long companyId;
  private Long itemId;
  private Integer valuationYear;
  private BigDecimal openingQuantity;
  private BigDecimal openingUnitCost;
  private BigDecimal openingValue;
  private BigDecimal purchasesQuantity;
  private BigDecimal purchasesValue;
  private BigDecimal salesQuantity;
  private BigDecimal adjustmentsQuantity;
  private BigDecimal closingQuantity;
  private BigDecimal closingUnitCost;
  private BigDecimal closingValue;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
}
