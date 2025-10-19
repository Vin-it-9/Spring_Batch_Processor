package org.payroll_batch_processor.listener;


import org.springframework.batch.core.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class PayrollJobListener implements JobExecutionListener {

    private final JdbcTemplate jdbcTemplate;

    public PayrollJobListener(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void beforeJob(JobExecution jobExecution) {
        System.out.println("Starting Payroll Job...");
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        if(jobExecution.getStatus() == BatchStatus.COMPLETED) {
            Integer count = jdbcTemplate.queryForObject(
                    "SELECT COUNT(*) FROM processed_payroll", Integer.class);
        } else {
            System.err.println("Payroll Job failed with status: " + jobExecution.getStatus());
        }
    }

}