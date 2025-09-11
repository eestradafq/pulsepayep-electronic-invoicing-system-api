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
@Table(name = "pending_credit")
public class PendingCreditEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long companyId;
  private Long voucherId;
  private Long customerId;
  private BigDecimal totalCreditAmount;
  private Integer installmentsCount;
  private BigDecimal installmentAmount;
  private BigDecimal totalPaidAmount;
  private BigDecimal remainingAmount;
  private BigDecimal overdueAmount;
  private LocalDate creditDate;
  private LocalDate firstDueDate;
  private LocalDate finalDueDate;
  private LocalDate lastPaymentDate;
  private String creditStatus;
  private LocalDate daysOverdue;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
}
