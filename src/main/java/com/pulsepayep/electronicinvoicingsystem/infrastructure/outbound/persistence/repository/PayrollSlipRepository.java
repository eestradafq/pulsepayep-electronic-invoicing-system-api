package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.PayrollSlipEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PayrollSlipRepository extends JpaRepository<PayrollSlipEntity, Long> {}
