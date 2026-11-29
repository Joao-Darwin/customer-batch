package com.darwin.customer_batch.batch.reader;

import com.darwin.customer_batch.models.Customer;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class CustomerBatchReader {

    @Bean
    protected FlatFileItemReader<Customer> reader() {
        return new FlatFileItemReaderBuilder<Customer>()
                .resource(new ClassPathResource("data.csv"))
                .name("csv-reader")
                .linesToSkip(1)
                .delimited()
                .names("name", "email", "age")
                .fieldSetMapper(fieldSet -> new Customer(
                        fieldSet.readString("name"),
                        fieldSet.readString("email"),
                        fieldSet.readInt("age")
                ))
                .build();
    }
}
