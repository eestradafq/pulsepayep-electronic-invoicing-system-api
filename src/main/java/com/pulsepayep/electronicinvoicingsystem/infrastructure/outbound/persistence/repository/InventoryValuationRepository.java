package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.InventoryValuationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryValuationRepository
    extends JpaRepository<InventoryValuationEntity, Long> {}
