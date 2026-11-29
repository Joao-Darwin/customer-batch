package com.darwin.customer_batch;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.EnableJdbcJobRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableBatchProcessing
@EnableJdbcJobRepository
public class CustomerBatchApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerBatchApplication.class, args);
	}

}
