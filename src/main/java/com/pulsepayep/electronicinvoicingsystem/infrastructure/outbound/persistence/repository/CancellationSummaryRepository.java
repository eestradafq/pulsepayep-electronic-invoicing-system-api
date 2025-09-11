package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.CancellationSummaryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CancellationSummaryRepository
    extends JpaRepository<CancellationSummaryEntity, Long> {}
