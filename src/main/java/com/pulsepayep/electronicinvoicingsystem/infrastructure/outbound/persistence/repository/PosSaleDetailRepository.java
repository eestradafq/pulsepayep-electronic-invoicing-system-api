package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.PosSaleDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PosSaleDetailRepository extends JpaRepository<PosSaleDetailEntity, Long> {}
