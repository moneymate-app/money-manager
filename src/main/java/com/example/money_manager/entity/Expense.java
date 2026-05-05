package com.example.money_manager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String category;
    
    private int amount;

    public Expense(){
    }

    public Expense(String category,int amount){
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

    public void setCategory(String category){
        this.category=category;
    }

    public void setAmount(int amount){
        this.amount=amount;
    }
}
