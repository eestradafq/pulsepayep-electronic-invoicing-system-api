package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.PendingCreditEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PendingCreditRepository extends JpaRepository<PendingCreditEntity, Long> {}
