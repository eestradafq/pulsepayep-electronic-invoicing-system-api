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
@Table(name = "payroll_period")
public class PayrollPeriodEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long companyId;
  private Integer periodYear;
  private Integer periodMonth;
  private String periodName;
  private LocalDate startDate;
  private LocalDate endDate;
  private LocalDate paymentDate;
  private String periodStatus;
  private Integer totalEmployees;
  private BigDecimal totalGrossAmount;
  private BigDecimal totalDeductions;
  private BigDecimal totalNetAmount;
  private LocalDateTime createdDate;
  private String createdBy;
}
