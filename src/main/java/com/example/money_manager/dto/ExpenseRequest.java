package com.example.money_manager.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class  ExpenseRequest {

    @NotBlank
    private String category;

    @Min(1)
    private int amount;

    // コンストラクタ
    public ExpenseRequest() {
    }

    public String getCategory(){
        return category;
    };

    public void setCategory(String category){
        this.category=category;
    }

    public int getAmount(){
        return amount;
    };

    public void setAmount(int amount){
        this.amount=amount;
    }
    
}
