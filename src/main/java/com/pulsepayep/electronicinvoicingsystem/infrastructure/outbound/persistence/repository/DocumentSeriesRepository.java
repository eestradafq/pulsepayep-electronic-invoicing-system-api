package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.DocumentSeriesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentSeriesRepository extends JpaRepository<DocumentSeriesEntity, Long> {}
