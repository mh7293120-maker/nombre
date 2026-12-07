/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.personalfinance.dao;
import com.personalfinance.database.DatabaseConnection;
import com.personalfinance.model.Budget;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.time.YearMonth;

/**
 *
 * @author marti
 */
public class BudgetDAO {
    public boolean addBudget(Budget budget){
        String sql = "INSERT INTO budgets "
                + "Category, month, limit_amount"
                + "VALUES(?, ?, ?)";
        try(Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, budget.getCategory());
            statement.setString(2, budget.getMonth().toString());
            statement.getBigDecimal(3, budget.getLimitAmount());
            return statement.executeUpdate()>0;
        }catch(SQLException e){
        System.out.println("ERROR adding budget: " + e.getMessage());
        return false;
    }
}
    public List<Budget>getALlBudgets(){
        List<Budget>budgets = new ArrayList<>();
        String sql = "SELECT*FROM budgets ORDERR BY month DESC ";
       try(Connection connection = DatabaseConnection.getConnection();
               PreparedStatement statement = connection.preparedStatement(sql);
               ResultSet result = statement.executeQuery()){
           while(result.next()){
               Budget budget = new Budget(
               result.getInt("id"),
               result.getString("Category"),
               YearMonth.parse(result.getString("month")),
               result.getBigDecimal("limit_amount"
               );
               budgets.add(budget)
           }
       }catch(SQLException e){
           System.out.println("Error retrieving budgets: " + e.getMessage());
       }
        return budgets ;
    }
    public boolean deleteBudget(int id){
        String sql = "DELETE FROM budgets WHERE id ?";
        try(Connection connection = DatabasesConnection.getConnection();
                PreparedStatement statement = connection.PreparedStatement(sql)){
            statement.setInt(1, id);
            return statementexecuteUpdate()>0;
        }catch(SQLException e){
            System.out.println("ERROR DELETING budget: " + e.getMessage());
            return false; 
        }
    }
}    
    
