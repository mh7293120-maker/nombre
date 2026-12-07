/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.personalfinance.view;
import com.personalfinance.dao.TransactionDAO;
import com.personalfinance.model.Transaction;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.time.LocalDate;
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
public class TransactionsPanel extends JPanel {
    private final TransactionDAO transactionDAO = new TransactionDAO();
    private JComboBox<String> typeComboBox;
    private JComboBox<String> categoryComboBox;
    private JTextField descriptionField;
    private JTextField amountField;
    private JTextField dateField;
    private JTable transactionTable;
    private DefaultTableModel tableModel;
    public TransactionsPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        createForm();
        createTable();
        loadTransactions();
    }
    private void createForm() {
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Registrar movimiento"));
        typeComboBox = new JComboBox<>(new String[]{"INCOME", "EXPENSE"});
        categoryComboBox = new JComboBox<>(new String[]{
            "Food", "Transport", "Leisure", "Health", "Education", "Other"
        });
        descriptionField = new JTextField();
        amountField = new JTextField();
        dateField = new JTextField(LocalDate.now().toString());
        formPanel.add(new JLabel("Tipo:"));
        formPanel.add(typeComboBox);
        formPanel.add(new JLabel("Categoría:"));
        formPanel.add(categoryComboBox);
        formPanel.add(new JLabel("Descripción:"));
        formPanel.add(descriptionField);
        formPanel.add(new JLabel("Cantidad:"));
        formPanel.add(amountField);
        formPanel.add(new JLabel("Fecha (YYYY-MM-DD):"));
        formPanel.add(dateField);
        JButton addButton = new JButton("Guardar movimiento");
        JButton deleteButton = new JButton("Eliminar seleccionado");
        formPanel.add(addButton);
        formPanel.add(deleteButton);
        addButton.addActionListener(e -> addTransaction());
        deleteButton.addActionListener(e -> deleteTransaction());
        add(formPanel, BorderLayout.NORTH);
    }
    private void createTable() {
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Type", "Category", "Description", "Amount", "Date"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        transactionTable = new JTable(tableModel);
        add(new JScrollPane(transactionTable), BorderLayout.CENTER);
    }
    private void addTransaction() {
        try {
            String type = typeComboBox.getSelectedItem().toString();
            String category = categoryComboBox.getSelectedItem().toString();
            String description = descriptionField.getText().trim();
            BigDecimal amount = new BigDecimal(amountField.getText().trim());
            LocalDate date = LocalDate.parse(dateField.getText().trim());
            if (description.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Escribe una descripción.");
                return;
            }
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor que cero.");
                return;
            }
            Transaction transaction = new Transaction(
                    0, type, category, description, amount, date
            );
            if (transactionDAO.addTransaction(transaction)) {
                JOptionPane.showMessageDialog(this, "Movimiento guardado correctamente.");
                descriptionField.setText("");
                amountField.setText("");
                dateField.setText(LocalDate.now().toString());
                loadTransactions();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo guardar el movimiento.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingresa una cantidad válida.");
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "La fecha debe tener el formato YYYY-MM-DD.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    private void loadTransactions() {
        tableModel.setRowCount(0);
        List<Transaction> transactions = transactionDAO.getAllTransactions();
        for (Transaction transaction : transactions) {
            tableModel.addRow(new Object[]{
                transaction.getId(),
                transaction.getType(),
                transaction.getCategory(),
                transaction.getDescription(),
                transaction.getAmount(),
                transaction.getDate()
            });
        }
    }
    private void deleteTransaction() {
        int selectedRow = transactionTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un movimiento.");
            return;
        }
        int id = (int) tableModel.getValueAt(selectedRow, 0);
        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas eliminar este movimiento?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );
        if (confirmation == JOptionPane.YES_OPTION) {
            if (transactionDAO.deleteTransaction(id)) {
                JOptionPane.showMessageDialog(this, "Movimiento eliminado.");
                loadTransactions();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar el movimiento.");
            }
        }
    }
}
