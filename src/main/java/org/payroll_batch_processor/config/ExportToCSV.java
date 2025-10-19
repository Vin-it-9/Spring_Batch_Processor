package org.payroll_batch_processor.config;


import org.payroll_batch_processor.model.ProcessedPayroll;
import org.springframework.batch.core.*;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.*;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.transform.*;
import org.springframework.context.annotation.*;
import org.springframework.core.io.FileSystemResource;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
public class ExportToCSV {

    @Bean
    public JdbcCursorItemReader<ProcessedPayroll> jdbcCursorItemReader(DataSource dataSource) {
        JdbcCursorItemReader<ProcessedPayroll> reader = new JdbcCursorItemReader<>();
        reader.setDataSource(dataSource);
        reader.setSql("SELECT * FROM processed_payroll");
        reader.setRowMapper(new BeanPropertyRowMapper<>(ProcessedPayroll.class));
        return reader;
    }

    @Bean
    public FlatFileItemWriter<ProcessedPayroll> csvWriter() {
        FlatFileItemWriter<ProcessedPayroll> writer = new FlatFileItemWriter<>();
        writer.setResource(new FileSystemResource("processed_payroll_export.csv"));

        DelimitedLineAggregator<ProcessedPayroll> lineAggregator = new DelimitedLineAggregator<>();
        lineAggregator.setDelimiter(",");

        BeanWrapperFieldExtractor<ProcessedPayroll> fieldExtractor = new BeanWrapperFieldExtractor<>();
        fieldExtractor.setNames(new String[] {"id", "name", "salary", "tax", "bonus", "netSalary"});
        lineAggregator.setFieldExtractor(fieldExtractor);

        writer.setHeaderCallback(writer1 -> writer1.write("id,name,salary,tax,bonus,net_salary"));
        writer.setLineAggregator(lineAggregator);
        return writer;
    }

    @Bean
    public Job exportJob(JobRepository jobRepository, Step exportStep) {
        return new JobBuilder("exportJob", jobRepository)
                .flow(exportStep)
                .end()
                .build();
    }

    @Bean
    public Step exportStep(JobRepository jobRepository,
                           PlatformTransactionManager transactionManager,
                           JdbcCursorItemReader<ProcessedPayroll> reader,
                           FlatFileItemWriter<ProcessedPayroll> writer) {
        return new StepBuilder("exportStep", jobRepository)
                .<ProcessedPayroll, ProcessedPayroll>chunk(10, transactionManager)
                .reader(reader)
                .writer(writer)
                .build();
    }

}