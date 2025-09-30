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
@Table(name = "item")
public class ItemEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long companyId;
  private Long warehouseId;
  private Long categoryId;
  private Long unitMeasureId;
  private String itemType;
  private String itemCode;
  private String barcode;
  private String name;
  private String description;
  private String brand;
  private String model;
  private String image;
  private String imageMimeType;
  private BigDecimal purchasePrice;
  private BigDecimal salePrice;
  private BigDecimal wholesalePrice;
  private BigDecimal distributorPrice;
  private BigDecimal currentStock;
  private BigDecimal minimumStock;
  private BigDecimal maximumStock;
  private Boolean stockControlEnabled;
  private String sunatProductCode;
  private String igvTaxTypeCode;
  private String igvAffectationCode;
  private Boolean iscApplicable;
  private String iscType;
  private Boolean icbperApplicable;
  private BigDecimal icbperAmount;
  private BigDecimal weight;
  private String batchLot;
  private String sanitaryRegistration;
  private String manufacturer;
  private String originCountry;
  private LocalDate manufacturingDate;
  private LocalDate expiryDate;
  private Integer unitsSold;
  private BigDecimal totalSalesAmount;
  private LocalDate lastSaleDate;
  private Boolean isActive;
  private LocalDateTime createdDate;
  private LocalDateTime modifiedDate;
  private String createdBy;
  private String modifiedBy;
}
