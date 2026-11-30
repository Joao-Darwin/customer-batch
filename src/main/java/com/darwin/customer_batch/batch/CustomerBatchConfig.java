package com.darwin.customer_batch.batch;

import com.darwin.customer_batch.batch.processor.CustomerProcessingResult;
import com.darwin.customer_batch.batch.processor.CustomerProcessor;
import com.darwin.customer_batch.models.Customer;
import org.springframework.batch.core.listener.JobExecutionListener;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.support.ClassifierCompositeItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerBatchConfig {

    @Bean
    protected Step saveStep(
            JobRepository jobRepository,
            FlatFileItemReader<Customer> reader,
            CustomerProcessor processor,
            ClassifierCompositeItemWriter<CustomerProcessingResult> customerClassifierWriter,
            JobExecutionListener listener
    ) {
        return new StepBuilder("customer-step", jobRepository)
                .<Customer, CustomerProcessingResult>chunk(1000)
                .reader(reader)
                .processor(processor)
                .writer(customerClassifierWriter)
                .listener(listener)
                .build();
    }

}
