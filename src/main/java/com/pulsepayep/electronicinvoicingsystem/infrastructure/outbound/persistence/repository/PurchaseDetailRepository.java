package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.PurchaseDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseDetailRepository extends JpaRepository<PurchaseDetailEntity, Long> {}
