package com.example.etbackend.Controller;


import com.example.etbackend.Model.Budget;
import com.example.etbackend.Service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class BudgetController {

    @Autowired
    BudgetService budgetService;

    @GetMapping("/budgets")
    public List<Budget> getBudgets(){
        return budgetService.getBudgets();
    }

    @PostMapping("/budgets")
    public ResponseEntity<Budget> saveBudgets(@RequestBody Budget budget){
        Budget item = budgetService.saveBudgets(budget);
        return ResponseEntity.ok(item);
    }

    @PutMapping("/budgets/{id}")
    public String updateBudgets(@PathVariable int id , @RequestBody Budget budget){
        budgetService.updateBudgets(id,budget);
        return "Updated...";
    }
}
