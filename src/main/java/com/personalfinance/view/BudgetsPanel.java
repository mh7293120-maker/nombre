/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.personalfinance.view;
import com.personalfinance.dao.BudgetDAO;
import com.personalfinance.model.Budget;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author marti
 */
public class BudgetsPanel extends JPanel {
    private final BudgetDAO budgetDAO = new BudgetDAO();
    private JComboBox<String> categoryComboBox;
    private JTextField amountField;
    private JTextField monthField;
    private JTable budgetTable;
    private DefaultTableModel tableModel;
    public BudgetsPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        createForm();
        createTable();
        loadBudgets();
    }
    private void createForm() {
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Set monthly budget"));
        categoryComboBox = new JComboBox<>(new String[]{
            "Food", "Transport", "Leisure", "Health", "Education", "Other"
        });
        amountField = new JTextField();
        monthField = new JTextField(YearMonth.now().toString());
        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryComboBox);
        formPanel.add(new JLabel("Budget limit:"));
        formPanel.add(amountField);
        formPanel.add(new JLabel("Month (YYYY-MM):"));
        formPanel.add(monthField);
        JButton saveButton = new JButton("Save budget");
        JButton deleteButton = new JButton("Delete selected");
        formPanel.add(saveButton);
        formPanel.add(deleteButton);
        saveButton.addActionListener(e -> addBudget());
        deleteButton.addActionListener(e -> deleteBudget());
        add(formPanel, BorderLayout.NORTH);
    }
    private void createTable() {
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Category", "Month", "Budget Limit"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        budgetTable = new JTable(tableModel);
        add(new JScrollPane(budgetTable), BorderLayout.CENTER);
    }
    private void addBudget() {
        try {
            String category = categoryComboBox.getSelectedItem().toString();
            BigDecimal amount = new BigDecimal(amountField.getText().trim());
            YearMonth month = YearMonth.parse(monthField.getText().trim());
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                JOptionPane.showMessageDialog(this,
                        "The budget limit must be greater than zero.");
                return;
            }
            Budget budget = new Budget(0, category, month, amount);
            if (budgetDAO.addBudget(budget)) {
                JOptionPane.showMessageDialog(this, "Budget saved successfully!");
                amountField.setText("");
                loadBudgets();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Could not save the budget. Check if this category already has a budget for that month.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid amount.");
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this,
                    "Enter the month using YYYY-MM format.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    private void loadBudgets() {
        tableModel.setRowCount(0);
        List<Budget> budgets = budgetDAO.getAllBudgets();
        for (Budget budget : budgets) {
            tableModel.addRow(new Object[]{
                budget.getId(),
                budget.getCategory(),
                budget.getMonth(),
                budget.getLimitAmount()
            });
        }
    }
    private void deleteBudget() {
        int selectedRow = budgetTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a budget first.");
            return;
        }
        int id = (int) tableModel.getValueAt(selectedRow, 0);
        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Do you want to delete this budget?",
                "Confirm deletion",
                JOptionPane.YES_NO_OPTION
        );
        if (confirmation == JOptionPane.YES_OPTION) {
            if (budgetDAO.deleteBudget(id)) {
                JOptionPane.showMessageDialog(this, "Budget deleted successfully!");
                loadBudgets();
            } else {
                JOptionPane.showMessageDialog(this, "Could not delete the budget.");
            }
        }
    }
}
