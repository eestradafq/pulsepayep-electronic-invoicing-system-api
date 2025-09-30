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
@Table(name = "inventory")
public class InventoryEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long itemId;
  private Long warehouseId;
  private BigDecimal currentStock;
  private BigDecimal minimumStock;
  private BigDecimal maximumStock;
  private BigDecimal reservedStock;
  private BigDecimal availableStock;
  private BigDecimal averageCost;
  private BigDecimal lastPurchaseCost;
  private LocalDateTime lastMovementDate;
  private BigDecimal reorderPoint;
  private LocalDateTime lastUpdatedDate;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
}
