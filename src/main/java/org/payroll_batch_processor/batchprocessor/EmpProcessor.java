package org.payroll_batch_processor.batchprocessor;

import org.payroll_batch_processor.model.*;
import org.springframework.batch.item.ItemProcessor;

public class EmpProcessor implements ItemProcessor<Employee, ProcessedPayroll> {

    private static final double TAX_RATE = 0.10;
    private static final double BONUS_RATE = 0.05;
    private static final double BONUS_THRESHOLD = 60000;

    @Override
    public ProcessedPayroll process(final Employee employee) throws Exception {

        double tax = employee.getSalary() * TAX_RATE;

        double bonus = 0;

        if (employee.getSalary() > BONUS_THRESHOLD) {
            bonus = employee.getSalary() * BONUS_RATE;
        }

        double netSalary = employee.getSalary() - tax + bonus;

        ProcessedPayroll processedPayroll = new ProcessedPayroll(
                employee.getId(),
                employee.getName(),
                employee.getSalary(),
                tax,
                bonus,
                netSalary
        );

        return processedPayroll;

    }
}