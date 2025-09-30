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
@Table(name = "pos_sale")
public class PosSaleEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Long companyId;
  private Long voucherId;
  private Long warehouseId;
  private Long customerId;
  private Long cashSessionId;
  private Long priceLevelId;
  private String terminalCode;
  private String saleChannel;
  private String saleStatus;
  private LocalDateTime createdDate;
}
