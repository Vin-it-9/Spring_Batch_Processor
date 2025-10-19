package org.payroll_batch_processor;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableBatchProcessing
@EnableScheduling
@OpenAPIDefinition(info = @Info(title = "Payroll Batch Processor API"))
public class PayrollBatchProcessorApplication {

    public static void main(String[] args) {

        SpringApplication.run(PayrollBatchProcessorApplication.class, args);
    }

}
