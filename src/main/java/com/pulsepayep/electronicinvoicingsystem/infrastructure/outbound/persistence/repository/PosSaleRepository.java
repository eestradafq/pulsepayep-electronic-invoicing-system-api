package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.PosSaleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PosSaleRepository extends JpaRepository<PosSaleEntity, Long> {}
