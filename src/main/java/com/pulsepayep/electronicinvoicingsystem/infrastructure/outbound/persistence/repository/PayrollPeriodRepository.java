package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.PayrollPeriodEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PayrollPeriodRepository extends JpaRepository<PayrollPeriodEntity, Long> {}
