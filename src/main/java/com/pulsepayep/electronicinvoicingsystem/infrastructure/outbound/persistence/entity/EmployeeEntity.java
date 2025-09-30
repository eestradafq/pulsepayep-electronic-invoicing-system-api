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
@Table(name = "employee")
public class EmployeeEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long companyId;
  private Long userId;
  private Long bossEmployeeId;
  private String employeeCode;
  private String firstName;
  private String lastName;
  private String documentType;
  private String documentNumber;
  private LocalDate birthDate;
  private String maritalStatus;
  private LocalDate hireDate;
  private LocalDate terminationDate;
  private String jobTitle;
  private String department;
  private BigDecimal baseSalary;
  private String salaryType;
  private String bankAccount;
  private String bankName;
  private String cci;
  private String employmentStatus;
  private Boolean isActive;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
}
