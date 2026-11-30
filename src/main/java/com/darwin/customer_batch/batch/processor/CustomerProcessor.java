package com.darwin.customer_batch.batch.processor;

import com.darwin.customer_batch.models.Customer;
import com.darwin.customer_batch.models.RejectedCustomer;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class CustomerProcessor implements ItemProcessor<Customer, CustomerProcessingResult> {

    private final CustomerEmailCache emailCache;

    public CustomerProcessor(CustomerEmailCache emailCache) {
        this.emailCache = emailCache;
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

        String email = customer.getEmail().trim().toLowerCase(Locale.ROOT);

        if (emailCache.alreadyRegistered(email)) {
            return new CustomerProcessingResult(
                    null,
                    new RejectedCustomer(customer.getName(), "Cliente já cadastrado")
            );
        }

        if (emailCache.alreadyProcessed(email)) {
            return new CustomerProcessingResult(
                    null,
                    new RejectedCustomer(customer.getName(), "E-mail duplicado no arquivo")
            );
        }

        Customer processedCustomer = new Customer(
                customer.getName().trim().toUpperCase(Locale.ROOT),
                email,
                customer.getAge()
        );

        return new CustomerProcessingResult(processedCustomer, null);
    }
}
