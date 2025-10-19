package org.payroll_batch_processor.config;


import org.payroll_batch_processor.batchprocessor.EmpProcessor;
import org.payroll_batch_processor.listener.PayrollJobListener;
import org.payroll_batch_processor.model.Employee;
import org.payroll_batch_processor.model.ProcessedPayroll;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.BeanPropertyItemSqlParameterSourceProvider;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
public class BatchConfig {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private PlatformTransactionManager transactionManager;

    @Bean
    public FlatFileItemReader<Employee> reader() {
        FlatFileItemReader<Employee> reader = new FlatFileItemReader<>();
        reader.setResource(new ClassPathResource("employee.csv"));
        reader.setLinesToSkip(1);

        DefaultLineMapper<Employee> lineMapper = new DefaultLineMapper<>();

        DelimitedLineTokenizer tokenizer = new DelimitedLineTokenizer();
        tokenizer.setNames("id", "name", "salary");

        BeanWrapperFieldSetMapper<Employee> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(Employee.class);

        lineMapper.setLineTokenizer(tokenizer);
        lineMapper.setFieldSetMapper(fieldSetMapper);

        reader.setLineMapper(lineMapper);
        return reader;
    }

    @Bean
    public EmpProcessor processor() {
        return new EmpProcessor();
    }

    @Bean
    public JdbcBatchItemWriter<ProcessedPayroll> writer(DataSource dataSource) {

        JdbcBatchItemWriter<ProcessedPayroll> writer = new JdbcBatchItemWriter<>();
        writer.setItemSqlParameterSourceProvider(new BeanPropertyItemSqlParameterSourceProvider<>());
        writer.setSql("INSERT INTO processed_payroll (id, name, salary, tax, bonus, net_salary) " +
                "VALUES (:id, :name, :salary, :tax, :bonus, :netSalary) " +
                "ON DUPLICATE KEY UPDATE " +
                "name = :name, salary = :salary, tax = :tax, " +
                "bonus = :bonus, net_salary = :netSalary");
        writer.setDataSource(dataSource);

        return writer;
    }

    @Bean
    public Job payrollJob(PayrollJobListener listener, Step step1) {

        return new JobBuilder("payrollJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .listener(listener)
                .flow(step1)
                .end()
                .build();

    }

    @Bean
    public Step step1(FlatFileItemReader<Employee> reader, EmpProcessor processor, JdbcBatchItemWriter<ProcessedPayroll> writer) {

        return new StepBuilder("step1", jobRepository)
                .<Employee, ProcessedPayroll>chunk(500, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .faultTolerant()
                .retry(Exception.class)
                .retryLimit(3)
                .build();
    }

}