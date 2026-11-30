package com.darwin.customer_batch.repositories;

import com.darwin.customer_batch.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Set;
import java.util.UUID;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    boolean existsByEmail(String email);

    @Query("SELECT c.email FROM Customer c")
    Set<String> findAllEmails();
}
