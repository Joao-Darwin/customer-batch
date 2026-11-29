package com.darwin.customer_batch.batch.processor;

import com.darwin.customer_batch.models.Customer;
import com.darwin.customer_batch.models.RejectedCustomer;
import com.darwin.customer_batch.repositories.CustomerRepository;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CustomerProcessor implements ItemProcessor<Customer, CustomerProcessingResult> {

    private final CustomerRepository customerRepository;

    @Autowired
    public CustomerProcessor(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerProcessingResult process(Customer customer) throws Exception {

        if (customer.getName() == null || customer.getName().isBlank()) {
            return null;
        }

        if (customer.getAge() < 18) {
            return new CustomerProcessingResult(
                    null,
                    new RejectedCustomer(customer.getName(), "Idade inválida")
            );
        }

        if (customerRepository.existsByEmail(customer.getEmail())) {
            return new CustomerProcessingResult(
                    null,
                    new RejectedCustomer(customer.getName(), "Cliente já cadastrado")
            );
        }

        Customer processedCustomer = new Customer(
                customer.getName().toUpperCase(),
                customer.getEmail().toLowerCase(),
                customer.getAge()
        );

        return new CustomerProcessingResult(processedCustomer, null);
    }
}
