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
@Table(name = "cash_profit")
public class CashProfitEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long companyId;
  private LocalDate periodStart;
  private LocalDate periodEnd;
  private BigDecimal totalIncome;
  private BigDecimal totalExpenses;
  private BigDecimal grossProfit;
  private BigDecimal profitMargin;
  private String approvalStatus;
  private LocalDateTime approvedDate;
  private String notes;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
}
