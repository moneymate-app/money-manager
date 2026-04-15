package com.example.money_manager.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.money_manager.dto.ExpenseDto;

@RestController
public class ExpenseController {
    
    @GetMapping("/api/expenses")
    public List<ExpenseDto>getExpenses(){
        return List.of(
            new ExpenseDto("食費",1200),
            new ExpenseDto("交通費",500)
        );
    }
}
