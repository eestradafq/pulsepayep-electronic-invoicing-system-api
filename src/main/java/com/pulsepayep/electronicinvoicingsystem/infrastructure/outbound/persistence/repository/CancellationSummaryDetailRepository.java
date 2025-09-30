package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.CancellationSummaryDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CancellationSummaryDetailRepository
    extends JpaRepository<CancellationSummaryDetailEntity, Long> {}
