package com.darwin.customer_batch.batch.processor;

import com.darwin.customer_batch.models.Customer;
import com.darwin.customer_batch.models.RejectedCustomer;

public record CustomerProcessingResult(
        Customer customer,
        RejectedCustomer rejectedCustomer
) {
    public boolean isValid() {
        return customer != null;
    }
}