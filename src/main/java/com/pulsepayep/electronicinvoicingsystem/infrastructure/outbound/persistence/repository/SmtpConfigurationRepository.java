package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.SmtpConfigurationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SmtpConfigurationRepository extends JpaRepository<SmtpConfigurationEntity, Long> {}
