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
@Table(name = "inventory_movement")
public class InventoryMovementEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long itemId;
  private Long warehouseId;
  private LocalDateTime movementDate;
  private String movementType;
  private String transactionType;
  private String referenceDocumentType;
  private Long referenceDocumentId;
  private String referenceDocumentNumber;
  private BigDecimal quantity;
  private BigDecimal unitCost;
  private BigDecimal totalCost;
  private BigDecimal previousStock;
  private BigDecimal newStock;
  private BigDecimal previousAverageCost;
  private BigDecimal newAverageCost;
  private String batchLot;
  private LocalDate expiryDate;
  private String notes;
  private LocalDateTime createdDate;
  private String createdBy;
}
