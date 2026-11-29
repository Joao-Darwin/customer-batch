package com.darwin.customer_batch.batch.writer;

import com.darwin.customer_batch.batch.processor.CustomerProcessingResult;
import com.darwin.customer_batch.repositories.CustomerRepository;
import com.darwin.customer_batch.repositories.RejectedCustomerRepository;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.batch.infrastructure.item.support.ClassifierCompositeItemWriter;
import org.springframework.batch.infrastructure.item.support.builder.ClassifierCompositeItemWriterBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerBatchWriter {

    @Bean
    public ItemWriter<CustomerProcessingResult> customerWriter(
            CustomerRepository repository
    ) {
        return chunk -> repository.saveAll(
                chunk.getItems().stream()
                        .map(CustomerProcessingResult::customer)
                        .toList()
        );
    }

    @Bean
    public ItemWriter<CustomerProcessingResult> rejectedCustomerWriter(
            RejectedCustomerRepository repository
    ) {
        return chunk -> repository.saveAll(
                chunk.getItems().stream()
                        .map(CustomerProcessingResult::rejectedCustomer)
                        .toList()
        );
    }

    @Bean
    public ClassifierCompositeItemWriter<CustomerProcessingResult> customerClassifierWriter(
            @Qualifier("customerWriter")
            ItemWriter<CustomerProcessingResult> customerWriter,

            @Qualifier("rejectedCustomerWriter")
            ItemWriter<CustomerProcessingResult> rejectedCustomerWriter
    ) {
        return new ClassifierCompositeItemWriterBuilder<CustomerProcessingResult>()
                .classifier(result -> result.isValid()
                        ? customerWriter
                        : rejectedCustomerWriter)
                .build();
    }
}
