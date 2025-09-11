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
@Table(name = "payroll_slip_detail")
public class PayrollSlipDetailEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long payrollSlipId;
  private Integer lineNumber;
  private String conceptCode;
  private String conceptName;
  private String conceptType;
  private BigDecimal amount;
  private Boolean taxable;
  private LocalDateTime createdDate;
}
