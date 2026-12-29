package com.example.etbackend.Repository;

import com.example.etbackend.Model.Budget;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetRepo extends JpaRepository<Budget,Integer> {
}
