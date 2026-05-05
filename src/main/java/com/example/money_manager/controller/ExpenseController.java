package com.example.money_manager.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.example.money_manager.dto.ExpenseRequest;
import com.example.money_manager.dto.ExpenseResponse;
import com.example.money_manager.entity.Expense;
import com.example.money_manager.repository.ExpenseRepository;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5174")
@RestController

public class ExpenseController {

    private final ExpenseRepository expenseRepository;

    // コンストラクタインジェクション
    public ExpenseController(ExpenseRepository expenseRepository){
        this.expenseRepository = expenseRepository;
    }
    
    @GetMapping("/api/expenses")
    public List<ExpenseResponse>getExpenses(){

        List<Expense> expenseList = expenseRepository.findAll();
        return expenseList.stream()
            .map(e -> new ExpenseResponse(
                e.getId(),
                e.getCategory(),
                e.getAmount()
            ))
            .toList();
    }

    @PostMapping("/api/expenses")
    public ExpenseResponse aaddExpenses(@Valid @RequestBody ExpenseRequest request){

        // DTO → Entity
        Expense expense = new Expense(
            request.getCategory(),
            request.getAmount()
        );

        // DB保存
        Expense saved = expenseRepository.save(expense);

        // Entity → Response DTO
        return new ExpenseResponse(
            saved.getId(),
            saved.getCategory(),
            saved.getAmount()
        );
    }
}
