package com.darwin.customer_batch.batch;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.job.parameters.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerJobConfig {

    @Bean
    public Job customerJob(
            JobRepository jobRepository,
            Step saveStep
    ) {
        return new JobBuilder("customer-job", jobRepository)
                .incrementer(new RunIdIncrementer())
                .start(saveStep)
                .build();
    }
}