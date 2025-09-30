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
@Table(name = "pos_sale_detail")
public class PosSaleDetailEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long posSaleId;
  private Long voucherDetailId;
  private Long itemId;
  private BigDecimal quantity;
  private BigDecimal unitPrice;
  private BigDecimal discountAmount;
  private BigDecimal totalAmount;
  private LocalDateTime createdDate;
}
