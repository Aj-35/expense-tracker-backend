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

    public Transaction saveTransactions(Transaction transaction) {
        return transactionRepo.save(transaction);
    }

    public void deleteTransaction(int id) {
        transactionRepo.deleteById(id);
    }

    public void updateTransactions(int id, Transaction transactionData) {
        Transaction transactionItem = transactionRepo.findById(id).orElseThrow();

        transactionItem.setAmount(transactionData.getAmount());
        transactionItem.setDate(transactionData.getDate());
        transactionItem.setCategory(transactionData.getCategory());
        transactionItem.setType(transactionData.getType());
        transactionItem.setPaymentMethod(transactionData.getPaymentMethod());
        transactionItem.setDescription(transactionData.getDescription());
        transactionItem.setNotes(transactionData.getNotes());

        transactionRepo.save(transactionItem);

    }
}
