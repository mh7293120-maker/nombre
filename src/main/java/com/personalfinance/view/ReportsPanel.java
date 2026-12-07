/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.personalfinance.view;
import com.personalfinance.dao.TransactionDAO;
import com.personalfinance.model.Transaction;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author marti
 */
public class ReportsPanel extends JPanel {

    private final TransactionDAO transactionDAO = new TransactionDAO();

    private JLabel incomeLabel;
    private JLabel expensesLabel;
    private JLabel balanceLabel;
    private DefaultTableModel tableModel;

    public ReportsPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        createSummary();
        createTable();
        loadReport();
    }

    private void createSummary() {
        JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 15, 15));

        incomeLabel = createSummaryCard(
                summaryPanel, "Total Income", new Color(22, 163, 74));

        expensesLabel = createSummaryCard(
                summaryPanel, "Total Expenses", new Color(220, 38, 38));

        balanceLabel = createSummaryCard(
                summaryPanel, "Balance", new Color(37, 99, 235));

        add(summaryPanel, BorderLayout.NORTH);
    }

    private JLabel createSummaryCard(
            JPanel panel, String title, Color color) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 229, 235)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(new Color(107, 114, 128));
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel amountLabel = new JLabel("$0.00");
        amountLabel.setForeground(color);
        amountLabel.setFont(new Font("Arial", Font.BOLD, 23));

        card.add(titleLabel);
        card.add(amountLabel);

        panel.add(card);

        return amountLabel;
    }

    private void createTable() {
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));

        JLabel title = new JLabel("Financial Transaction Report");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        tableModel = new DefaultTableModel(
                new String[]{"Type", "Category", "Description", "Amount", "Date"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable reportTable = new JTable(tableModel);

        JButton refreshButton = new JButton("Refresh Report");
        refreshButton.addActionListener(e -> loadReport());

        tablePanel.add(title, BorderLayout.NORTH);
        tablePanel.add(new JScrollPane(reportTable), BorderLayout.CENTER);
        tablePanel.add(refreshButton, BorderLayout.SOUTH);

        add(tablePanel, BorderLayout.CENTER);
    }

    private void loadReport() {
        tableModel.setRowCount(0);

        BigDecimal totalIncome = BigDecimal.ZERO;
        BigDecimal totalExpenses = BigDecimal.ZERO;

        List<Transaction> transactions =
                transactionDAO.getAllTransactions();

        for (Transaction transaction : transactions) {

            if ("INCOME".equalsIgnoreCase(transaction.getType())) {
                totalIncome = totalIncome.add(transaction.getAmount());
            } else if ("EXPENSE".equalsIgnoreCase(transaction.getType())) {
                totalExpenses = totalExpenses.add(transaction.getAmount());
            }

            tableModel.addRow(new Object[]{
                transaction.getType(),
                transaction.getCategory(),
                transaction.getDescription(),
                transaction.getAmount(),
                transaction.getDate()
            });
        }

        BigDecimal balance = totalIncome.subtract(totalExpenses);

        incomeLabel.setText("$" + totalIncome.toString());
        expensesLabel.setText("$" + totalExpenses.toString());
        balanceLabel.setText("$" + balance.toString());
    }
}
