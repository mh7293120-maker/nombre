/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.personalfinance.dao;
import com.personalfinance.database.DatabaseConnection;
import com.personalfinance.model.Transactions;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author marti
 */
public class TransactionDAO {

    // Save a transaction
    public boolean addTransaction(Transactions transaction) {
        String sql = "INSERT INTO transactions "
                + "(type, category, description, amount, date) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, transaction.getType());
            statement.setString(2, transaction.getCategory());
            statement.setString(3, transaction.getDescription());
            statement.setBigDecimal(4, transaction.getAmount());
            statement.setDate(5, java.sql.Date.valueOf(transaction.getDate()));

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error adding transaction: " + e.getMessage());
            return false;
        }
    }

    // Get all transactions
    public List<Transactions> getAllTransactions() {
        List<Transactions> transactions = new ArrayList<>();

        String sql = "SELECT * FROM transactions ORDER BY date DESC";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                Transactions transaction = new Transactions(
                        result.getInt("id"),
                        result.getString("type"),
                        result.getString("category"),
                        result.getString("description"),
                        result.getBigDecimal("amount"),
                        result.getDate("date").toLocalDate()
                );

                transactions.add(transaction);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving transactions: " + e.getMessage());
        }

        return transactions;
    }

    // Update a transaction
    public boolean updateTransaction(Transactions transaction) {
        String sql = "UPDATE transactions SET type=?, category=?, "
                + "description=?, amount=?, date=? WHERE id=?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, transaction.getType());
            statement.setString(2, transaction.getCategory());
            statement.setString(3, transaction.getDescription());
            statement.setBigDecimal(4, transaction.getAmount());
            statement.setDate(5, java.sql.Date.valueOf(transaction.getDate()));
            statement.setInt(6, transaction.getId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error updating transaction: " + e.getMessage());
            return false;
        }
    }

    // Delete a transaction
    public boolean deleteTransaction(int id) {
        String sql = "DELETE FROM transactions WHERE id=?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error deleting transaction: " + e.getMessage());
            return false;
        }
    }
}
