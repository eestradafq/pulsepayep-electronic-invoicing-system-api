package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.KardexEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KardexRepository extends JpaRepository<KardexEntity, Long> {}
