package com.dishita.smartpay.controller;

import com.dishita.smartpay.model.Transaction;
import com.dishita.smartpay.repository.TransactionRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TransactionController {

    private final TransactionRepository repository;

    public TransactionController(TransactionRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/transactions")
    public List<Transaction> getTransactions() {
        return repository.findAll();
    }
}