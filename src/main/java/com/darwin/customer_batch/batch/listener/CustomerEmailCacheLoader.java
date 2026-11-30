package com.darwin.customer_batch.batch.listener;

import com.darwin.customer_batch.batch.processor.CustomerEmailCache;
import com.darwin.customer_batch.repositories.CustomerRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.listener.JobExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class CustomerEmailCacheLoader implements JobExecutionListener {

    private final CustomerRepository customerRepository;
    private final CustomerEmailCache emailCache;

    public CustomerEmailCacheLoader(
            CustomerRepository customerRepository,
            CustomerEmailCache emailCache
    ) {
        this.customerRepository = customerRepository;
        this.emailCache = emailCache;
    }

    @Override
    public void beforeJob(@NonNull JobExecution jobExecution) {
        emailCache.load(customerRepository.findAllEmails());
    }
}