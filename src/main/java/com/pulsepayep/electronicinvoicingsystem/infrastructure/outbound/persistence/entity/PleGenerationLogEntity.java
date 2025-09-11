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
@Table(name = "ple_generation_log")
public class PleGenerationLogEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long companyId;
  private Integer fiscalYear;
  private Integer fiscalMonth;
  private String sourceSystem;
  private String pleType;
  private String fileName;
  private String fileLocation;
  private LocalDateTime generatedDate;
  private String status;
  private LocalDateTime submissionDate;
  private String submissionTicket;
  private String sunatResponseCode;
  private String sunatResponseMessage;
}
