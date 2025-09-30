package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.PriceLevelEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PriceLevelRepository extends JpaRepository<PriceLevelEntity, Long> {}
