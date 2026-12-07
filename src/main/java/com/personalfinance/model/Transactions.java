/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.personalfinance.model;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 *
 * @author marti
 */
public class Transactions {
    private int id;
    private String type;
    private String category;
    private String description;
    private BigDecimal amount;
    private LocalDate date;
    
    //constructor 
    public Transactions(int id, String type, String category, String description, BigDecimal amount, LocalDate date){
        this.id = id;
        this.type = type;
        this.category = category;
        this.description = description;
        this.amount = amount;
        this.date = date;
    }
    //Getters
    public int getId(){
        return id;
    }
    public String getType(){
        return type;
    }
    public String getCategory(){
        return category;
    }
    public String getDescription(){
        return description;
    }
    public BigDecimal getAmount(){
        return amount;
    }
    public LocalDate getDate(){
        return date;
    }
    //setters
    public void setId(int id){
        this.id = id;
    }
    public void setType(String type){
        this.type = type;
    }
    public void setCategory(String category){
        this.category = category;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }
    public void setDate(LocalDate date){
        this.date = date;
    }
    
}
