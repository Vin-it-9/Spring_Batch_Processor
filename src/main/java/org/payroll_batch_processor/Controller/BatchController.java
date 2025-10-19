package org.payroll_batch_processor.Controller;


import org.springframework.batch.core.*;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;

@RestController
public class BatchController {

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private Job payrollJob;

    @Autowired
    private Job exportJob;

    @GetMapping("/run-batch")
    public String runBatch() {
        try {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addLong("time", System.currentTimeMillis())
                    .toJobParameters();

            jobLauncher.run(payrollJob, jobParameters);
            return "Batch job has been initiated!";
        } catch (Exception e) {
            return "Error running batch job: " + e.getMessage();
        }
    }

    @GetMapping("/export-to-csv")
    public String exportToCsv() {
        try {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addLong("time", System.currentTimeMillis())
                    .toJobParameters();

            jobLauncher.run(exportJob, jobParameters);
            return "Export to CSV initiated! Check processed_payroll_export.csv file.";
        } catch (Exception e) {
            return "Error exporting to CSV: " + e.getMessage();
        }
    }

    @Scheduled(cron = "0 0 0 * * ?")
    public void runScheduledBatch() {
        try {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addLong("time", System.currentTimeMillis())
                    .toJobParameters();

            jobLauncher.run(payrollJob, jobParameters);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}