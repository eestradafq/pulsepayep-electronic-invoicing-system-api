package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.VoucherDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoucherDetailRepository extends JpaRepository<VoucherDetailEntity, Long> {}
