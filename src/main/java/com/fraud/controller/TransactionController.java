package com.fraud.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.fraud.model.Transaction;
import com.fraud.repository.TransactionRepository;
import com.fraud.service.FraudService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") 
public class TransactionController {

    @Autowired
    private TransactionRepository repository;

    @Autowired
    private FraudService fraudService;

    @PostMapping("/transaction")
    public String createTransaction(@RequestBody Transaction transaction) {

        String result = fraudService.detectFraud(transaction);

        transaction.setStatus(result);

        repository.save(transaction);

        return result;
    }
    @GetMapping("/transactions")
    public List<Transaction> getAllTransactions(){
        return repository.findAll();
}
}