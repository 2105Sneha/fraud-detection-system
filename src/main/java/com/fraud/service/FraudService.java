package com.fraud.service;

import org.springframework.stereotype.Service;
import com.fraud.model.Transaction;

@Service
public class FraudService {

    public String detectFraud(Transaction transaction) {

        if (transaction.getAmount() > 10000) {
            return "Fraud Detected - High Amount";
        }

        if (transaction.getLocation().equalsIgnoreCase("Unknown")) {
            return "Fraud Detected - Suspicious Location";
        }

        return "Transaction Approved";
    }
}