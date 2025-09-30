package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.PleGenerationLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PleGenerationLogRepository extends JpaRepository<PleGenerationLogEntity, Long> {}
