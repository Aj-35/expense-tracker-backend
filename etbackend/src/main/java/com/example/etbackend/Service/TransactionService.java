package com.example.etbackend.Service;

import com.example.etbackend.Model.Transaction;
import com.example.etbackend.Repository.TransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    TransactionRepo transactionRepo;

    public List<Transaction> getTransactions() {
        return transactionRepo.findAll();
    }
}
