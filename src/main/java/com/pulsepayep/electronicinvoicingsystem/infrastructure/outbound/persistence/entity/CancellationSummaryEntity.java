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
@Table(name = "cancellation_summary")
public class CancellationSummaryEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long companyId;
  private LocalDate summaryDate;
  private String documentTypeCode;
  private Integer correlative;
  private String xmlFilename;
  private String xmlContent;
  private String sunatTicket;
  private String sunatStatus;
  private String sunatResponseCode;
  private String sunatResponseDescription;
  private String cdrZipBase64;
  private Integer vouchersCount;
  private BigDecimal totalCancelledAmount;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
}
