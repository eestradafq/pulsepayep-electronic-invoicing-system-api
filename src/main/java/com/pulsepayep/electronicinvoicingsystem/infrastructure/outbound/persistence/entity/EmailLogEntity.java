package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "email_log")
public class EmailLogEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long companyId;
  private Long customerId;
  private Long voucherId;
  private String recipientEmail;
  private String senderEmail;
  private String emailSubject;
  private String emailBody;
  private String attachmentsInfo;
  private String sendStatus;
  private String errorMessage;
  private Integer attemptsCount;
  private Integer maxAttempts;
  private LocalDateTime scheduledDate;
  private LocalDateTime sentDate;
  private LocalDateTime createdDate;
}
