package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.SunatConfigurationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SunatConfigurationRepository
    extends JpaRepository<SunatConfigurationEntity, Long> {}
