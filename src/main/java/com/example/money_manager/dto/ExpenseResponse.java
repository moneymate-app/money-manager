package com.example.money_manager.dto;

public class ExpenseResponse  {
    private Long id;
    private String category;
    private int amount;

    public ExpenseResponse(Long id,String category,int amount){
        this.id=id;
        this.category=category;
        this.amount=amount;
    }

    public Long getId(){
        return id;
    }

    public String getCategory(){
        return category;
    }

    public int getAmount(){
        return amount;
    }
    
}
