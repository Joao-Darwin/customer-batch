package com.darwin.customer_batch.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "rejected_customers")
public class RejectedCustomer {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String reason;

    public RejectedCustomer() {
    }

    public RejectedCustomer(UUID id, String name, String reason) {
        this.id = id;
        this.name = name;
        this.reason = reason;
    }

    public RejectedCustomer(String name, String reason) {
        this.name = name;
        this.reason = reason;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
