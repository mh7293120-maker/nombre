/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.personalfinance.model;
import java.math.BigDecimal;
import java.time.YearMonth;

/**
 *
 * @author marti
 */
public class Budget {
    private int id;
    private String category;
    private YearMonth month;
    private BigDecimal limitAmount;
    
    //Constructor
    public Budget(int id, String category, YearMonth month, BigDecimal limitAmount){
        this.id = id;
        this.category = category;
        this.month = month;
        this.limitAmount = limitAmount;
    }
    //Getters
    public int getId(){
        return id;
    }
    public String getCategory(){
        return category;
    }
    public YearMonth getMonth(){
        return month;
    }
    public BigDecimal getLimitAmount(){
        return limitAmount;
    }
    //Setters
    public void setId(int id){
        this.id = id;
    }
    public void setCategory(String category){
        this.category = category;
    }
    public void setMonth(YearMonth month){
        this.month = month;
    }
    public void setLimitAmount(BigDecimal limitAmount){
        this.limitAmount = limitAmount;
    }
}
