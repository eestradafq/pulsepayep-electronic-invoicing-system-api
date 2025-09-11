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
@Table(name = "employee_insurance_plan")
public class EmployeeInsurancePlanEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long companyId;
  private String planName;
  private String planType;
  private BigDecimal obligatoryRate;
  private BigDecimal commissionRate;
  private BigDecimal insuranceRate;
  private Boolean isActive;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
}
