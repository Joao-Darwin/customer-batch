package com.darwin.customer_batch.batch.processor;

import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class CustomerEmailCache {

    private final Set<String> existingEmails = ConcurrentHashMap.newKeySet();
    private final Set<String> processedEmails = ConcurrentHashMap.newKeySet();

    public void load(Set<String> emails) {
        existingEmails.clear();
        processedEmails.clear();

        emails.stream()
                .map(email -> email.trim().toLowerCase(Locale.ROOT))
                .forEach(existingEmails::add);
    }

    public boolean alreadyRegistered(String email) {
        return existingEmails.contains(email);
    }

    public boolean alreadyProcessed(String email) {
        return !processedEmails.add(email);
    }
}