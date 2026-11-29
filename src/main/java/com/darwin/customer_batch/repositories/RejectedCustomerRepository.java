package com.darwin.customer_batch.repositories;

import com.darwin.customer_batch.models.RejectedCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RejectedCustomerRepository extends JpaRepository<RejectedCustomer, UUID> {
}
