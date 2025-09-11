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
@Table(name = "payroll_slip")
public class PayrollSlipEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long companyId;
  private Long payrollPeriodId;
  private Long employeeId;
  private String slipNumber;
  private LocalDateTime generatedDate;
  private LocalDate paymentDate;
  private BigDecimal grossAmount;
  private BigDecimal totalAllowances;
  private BigDecimal totalDeductions;
  private BigDecimal employerContributions;
  private BigDecimal netPay;
  private String paymentStatus;
  private String notes;
  private LocalDateTime approvedDate;
}
