package org.payroll_batch_processor.repository;

import org.payroll_batch_processor.model.ProcessedPayroll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PayrollRepository extends JpaRepository<ProcessedPayroll,Integer> {


}
