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
@Table(name = "voucher")
public class VoucherEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long companyId;
  private Long documentSeriesId;
  private Long customerId;
  private Long referencedVoucherId;
  private Long cashSessionId;
  private String documentTypeCode;
  private String series;
  private Integer correlative;
  private LocalDate issueDate;
  private LocalDate dueDate;
  private String customerDocumentType;
  private String customerDocumentNumber;
  private String customerName;
  private String customerAddress;
  private String referenceDocumentTypeCode;
  private String referenceSeries;
  private Integer referenceCorrelative;
  private LocalDate referenceIssueDate;
  private String modificationReasonCode;
  private String modificationReason;
  private String currencyCode;
  private BigDecimal exchangeRate;
  private BigDecimal totalTaxedAmount;
  private BigDecimal totalUnaffectedAmount;
  private BigDecimal totalExemptAmount;
  private BigDecimal totalFreeAmount;
  private BigDecimal totalDiscountAmount;
  private BigDecimal totalIgvAmount;
  private BigDecimal totalIscAmount;
  private BigDecimal totalIcbperAmount;
  private BigDecimal totalOtherTaxesAmount;
  private BigDecimal totalAmount;
  private String paymentMethod;
  private Integer installmentsCount;
  private String internalStatus;
  private String sunatStatus;
  private String xmlHash;
  private String xmlContent;
  private String xmlFilePath;
  private String cdrZipBase64;
  private String cdrFilePath;
  private String sunatTicket;
  private String sunatResponseCode;
  private String sunatResponseDescription;
  private LocalDateTime signedDate;
  private LocalDateTime sentToSunatDate;
  private LocalDateTime acceptedBySunatDate;
  private LocalDate voidDate;
  private String voidReasonCode;
  private String voidReason;
  private String qrCodeData;
  private String pdfFilePath;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
}
