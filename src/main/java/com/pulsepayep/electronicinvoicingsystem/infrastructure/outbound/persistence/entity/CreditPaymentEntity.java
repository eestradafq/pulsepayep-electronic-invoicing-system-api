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
@Table(name = "credit_payment")
public class CreditPaymentEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long pendingCreditId;
  private Long cashSessionId;
  private Integer installmentNumber;
  private BigDecimal paymentAmount;
  private LocalDate paymentDate;
  private LocalDate dueDate;
  private String paymentMethod;
  private String referenceNumber;
  private String bankName;
  private String accountNumber;
  private String paymentStatus;
  private Boolean isOverduePayment;
  private Integer overdueDays;
  private BigDecimal penaltyAmount;
  private String receiptNumber;
  private String notes;
  private LocalDateTime createdDate;
  private String createdBy;
}
