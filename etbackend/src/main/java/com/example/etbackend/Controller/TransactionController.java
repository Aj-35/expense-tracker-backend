package com.example.etbackend.Controller;

import com.example.etbackend.Model.Transaction;
import com.example.etbackend.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class TransactionController {

    @Autowired
    TransactionService transactionService;

    @GetMapping("/transactions")
    public List<Transaction> getTransactions(){
        return transactionService.getTransactions();
    }

    @PostMapping("/transactions")
    public ResponseEntity<Transaction> saveTransactions(@RequestBody Transaction transaction){
        Transaction item = transactionService.saveTransactions(transaction);
        return ResponseEntity.ok(item);
    }

    @PutMapping("/transactions/{id}")
    public String updateTransaction(@PathVariable int id , @RequestBody Transaction transactionData){
        transactionService.updateTransactions(id,transactionData);
        return "Updated..";
    }

    @DeleteMapping("/transactions/{id}")
    public String deleteTransaction(@PathVariable int id){
        transactionService.deleteTransaction(id);
        return "Deleted..";
    }

}
