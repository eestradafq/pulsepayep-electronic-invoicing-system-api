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
@Table(name = "cancellation_summary_detail")
public class CancellationSummaryDetailEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long cancellationSummaryId;
  private Long voucherId;
  private Integer lineNumber;
  private String documentTypeCode;
  private String series;
  private Integer correlative;
  private LocalDate issueDate;
  private BigDecimal totalAmount;
  private String currencyCode;
  private String voidReasonCode;
  private String voidReasonDescription;
  private LocalDateTime createdDate;
}
