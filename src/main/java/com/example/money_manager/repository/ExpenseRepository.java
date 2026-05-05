package com.example.money_manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.money_manager.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense,Long> {
    
}
