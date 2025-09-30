package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.EmailLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailLogRepository extends JpaRepository<EmailLogEntity, Long> {}
