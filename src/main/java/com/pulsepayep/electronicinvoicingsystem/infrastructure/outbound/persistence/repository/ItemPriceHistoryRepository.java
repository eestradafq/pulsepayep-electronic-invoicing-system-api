package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.ItemPriceHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemPriceHistoryRepository extends JpaRepository<ItemPriceHistoryEntity, Long> {}
