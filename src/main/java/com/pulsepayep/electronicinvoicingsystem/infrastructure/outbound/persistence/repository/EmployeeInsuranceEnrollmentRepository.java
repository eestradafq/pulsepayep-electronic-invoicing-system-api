package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository;

import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.EmployeeInsuranceEnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeInsuranceEnrollmentRepository
    extends JpaRepository<EmployeeInsuranceEnrollmentEntity, Long> {}
