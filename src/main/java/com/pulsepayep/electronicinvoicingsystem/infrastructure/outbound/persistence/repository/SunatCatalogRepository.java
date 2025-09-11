package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.SunatCatalogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SunatCatalogRepository extends JpaRepository<SunatCatalogEntity, Long> {}
