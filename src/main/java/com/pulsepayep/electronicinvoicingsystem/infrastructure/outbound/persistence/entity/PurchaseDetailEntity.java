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
@Table(name = "purchase_detail")
public class PurchaseDetailEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long purchaseId;
  private Long itemId;
  private Long unitMeasureId;
  private Integer lineNumber;
  private BigDecimal quantity;
  private BigDecimal unitCost;
  private BigDecimal discountPercentage;
  private BigDecimal discountAmount;
  private BigDecimal lineSubtotal;
  private BigDecimal lineIgvAmount;
  private BigDecimal lineIscAmount;
  private BigDecimal lineIcbperAmount;
  private BigDecimal lineTotalAmount;
  private BigDecimal receivedQuantity;
  private BigDecimal pendingQuantity;
  private String notes;
  private LocalDateTime createdDate;
}
