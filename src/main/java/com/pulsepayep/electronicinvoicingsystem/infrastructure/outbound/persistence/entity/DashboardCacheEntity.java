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
@Table(name = "dashboard_cache")
public class DashboardCacheEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long companyId;
  private LocalDate cacheDate;
  private BigDecimal totalSalesAmount;
  private BigDecimal totalInvoicesAmount;
  private BigDecimal totalReceiptsAmount;
  private BigDecimal totalPurchasesAmount;
  private Integer vouchersCountTotal;
  private Integer vouchersCountAccepted;
  private Integer vouchersCountRejected;
  private Integer vouchersCountPending;
  private Integer customersCount;
  private Integer suppliersCount;
  private Integer itemsCount;
  private Integer activeUsersCount;
  private Integer lowStockItemsCount;
  private Integer outOfStockItemsCount;
  private BigDecimal inventoryValue;
  private LocalDateTime lastUpdatedDate;
}
