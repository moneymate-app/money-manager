package com.example.money_manager.dto;

public class ExpenseDto {

    // 分類
    private String category; 
    // 金額
    private int amount;

    // コンストラクタ
    public ExpenseDto(String category, int amount){
        this.category = category;
        this.amount = amount; 
    }

    //getter
    public String getCategory(){
        return category;
    } 
    
    public int getAmount(){
        return amount;
    }
}
