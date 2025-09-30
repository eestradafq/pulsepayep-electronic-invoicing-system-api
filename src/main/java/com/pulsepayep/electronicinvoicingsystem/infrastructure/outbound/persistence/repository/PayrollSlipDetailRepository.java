package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.PayrollSlipDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PayrollSlipDetailRepository extends JpaRepository<PayrollSlipDetailEntity, Long> {}
