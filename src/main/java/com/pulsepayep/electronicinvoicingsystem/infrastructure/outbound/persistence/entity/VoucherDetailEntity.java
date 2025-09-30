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
@Table(name = "voucher_detail")
public class VoucherDetailEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long voucherId;
  private Long itemId;
  private Integer lineNumber;
  private String itemCode;
  private String itemDescription;
  private String sunatProductCode;
  private String unitMeasureCode;
  private BigDecimal quantity;
  private BigDecimal unitValue;
  private BigDecimal unitPrice;
  private BigDecimal discountPercentage;
  private BigDecimal discountAmount;
  private BigDecimal lineTaxedAmount;
  private BigDecimal lineUnaffectedAmount;
  private BigDecimal lineExemptAmount;
  private BigDecimal lineFreeAmount;
  private String igvAffectationCode;
  private BigDecimal igvRate;
  private BigDecimal igvAmount;
  private String iscTypeCode;
  private BigDecimal iscRate;
  private BigDecimal iscAmount;
  private Boolean icbperApplicable;
  private BigDecimal icbperAmount;
  private BigDecimal otherTaxesAmount;
  private BigDecimal totalLineAmount;
  private String batchLot;
  private LocalDate expiryDate;
  private LocalDateTime createdDate;
}
