package com.example.etbackend.Service;

import com.example.etbackend.Model.Budget;
import com.example.etbackend.Repository.BudgetRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BudgetService {

    @Autowired
    BudgetRepo budgetRepo;


    public Budget saveBudgets(Budget budget){
        if(budgetRepo.count() > 0){
            throw new RuntimeException("Budget is already Exists");
        }
        return budgetRepo.save(budget);
    }

    public List<Budget> getBudgets() {
        return budgetRepo.findAll();
    }

    public void updateBudgets(int id, Budget budget) {
        Budget budgetItem = budgetRepo.findById(id).orElseThrow();

        budgetItem.setIncome(budget.getIncome());
        budgetItem.setFoodBudget(budget.getFoodBudget());
        budgetItem.setRentBudget(budget.getRentBudget());
        budgetItem.setBillsBudget(budget.getBillsBudget());

        budgetRepo.save(budgetItem);
    }
}
