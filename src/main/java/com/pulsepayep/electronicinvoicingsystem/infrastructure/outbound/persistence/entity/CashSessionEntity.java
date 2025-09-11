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
@Table(name = "cash_session")
public class CashSessionEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long companyId;
  private Long warehouseId;
  private LocalDate sessionDate;
  private LocalDateTime openingTime;
  private LocalDateTime closingTime;
  private String sessionStatus;
  private BigDecimal openingAmount;
  private BigDecimal totalSales;
  private BigDecimal totalPayments;
  private BigDecimal totalExpenses;
  private BigDecimal totalIncome;
  private BigDecimal calculatedClosing;
  private BigDecimal actualClosing;
  private BigDecimal difference;
  private Integer vouchersCount;
  private String firstVoucherNumber;
  private String lastVoucherNumber;
  private Integer cancelledVouchersCount;
  private String notes;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
}
