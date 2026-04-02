package com.fraud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fraud.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

}