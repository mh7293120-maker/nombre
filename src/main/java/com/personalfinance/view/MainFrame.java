/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.personalfinance.view;
import com.personalfinance.model.Transaction;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
/**
 *
 * @author marti
 */
public class MainFrame extends JFrame {

    private final Color backgroundColor = new Color(245, 247, 250);
    private final Color sidebarColor = new Color(31, 41, 55);
    private final Color accentColor = new Color(37, 99, 235);

    private CardLayout cardLayout;
    private JPanel contentPanel;

    private JLabel incomeAmountLabel;
    private JLabel expensesAmountLabel;
    private JLabel balanceAmountLabel;

    private final TransactionDAO transactionDAO = new TransactionDAO();

    public MainFrame() {
        setTitle("Personal Finance Manager");
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        createSidebar();
        createContent();
        updateDashboard();

        getContentPane().setBackground(backgroundColor);
    }

    // Create the sidebar menu
    private void createSidebar() {
        JPanel sidebar = new JPanel(new GridLayout(7, 1, 0, 10));

        sidebar.setBackground(sidebarColor);
        sidebar.setPreferredSize(new Dimension(230, 700));
        sidebar.setBorder(
                BorderFactory.createEmptyBorder(25, 15, 25, 15)
        );

        JLabel title = new JLabel("MY FINANCES");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        sidebar.add(title);
        sidebar.add(createMenuButton("Dashboard", "dashboard"));
        sidebar.add(createMenuButton("Transactions", "transactions"));
        sidebar.add(createMenuButton("Budgets", "budgets"));
        sidebar.add(createMenuButton("Reports", "reports"));

        add(sidebar, BorderLayout.WEST);
    }

    // Create menu buttons
    private JButton createMenuButton(String text, String cardName) {
        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(sidebarColor);
        button.setFocusPainted(false);
        button.setBorder(
                BorderFactory.createEmptyBorder(12, 10, 12, 10)
        );
        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.addActionListener(e -> {
            cardLayout.show(contentPanel, cardName);

            if ("dashboard".equals(cardName)) {
                updateDashboard();
            }
        });

        return button;
    }

    // Create application sections
    private void createContent() {
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        contentPanel.add(createDashboard(), "dashboard");
        contentPanel.add(new TransactionsPanel(), "transactions");
        contentPanel.add(new BudgetsPanel(), "budgets");
        contentPanel.add(new ReportsPanel(), "reports");

        add(contentPanel, BorderLayout.CENTER);

        cardLayout.show(contentPanel, "dashboard");
    }

    // Create dashboard
    private JPanel createDashboard() {
        JPanel dashboard = new JPanel(new BorderLayout(20, 20));

        dashboard.setBackground(backgroundColor);
        dashboard.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(new Color(31, 41, 55));

        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 20));
        cards.setBackground(backgroundColor);

        cards.add(createSummaryCard(
                "Total Income", new Color(22, 163, 74)
        ));

        cards.add(createSummaryCard(
                "Total Expenses", new Color(220, 38, 38)
        ));

        cards.add(createSummaryCard(
                "Balance", accentColor
        ));

        dashboard.add(heading, BorderLayout.NORTH);
        dashboard.add(cards, BorderLayout.CENTER);

        return dashboard;
    }

    // Create financial summary cards
    private JPanel createSummaryCard(String title, Color color) {
        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));

        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 229, 235)
                ),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        titleLabel.setForeground(new Color(107, 114, 128));

        JLabel amountLabel = new JLabel("$0.00");
        amountLabel.setFont(new Font("Arial", Font.BOLD, 25));
        amountLabel.setForeground(color);

        if (title.equals("Total Income")) {
            incomeAmountLabel = amountLabel;

        } else if (title.equals("Total Expenses")) {
            expensesAmountLabel = amountLabel;

        } else {
            balanceAmountLabel = amountLabel;
        }

        card.add(titleLabel);
        card.add(amountLabel);

        return card;
    }

    // Calculate financial totals
    private void updateDashboard() {
        BigDecimal totalIncome = BigDecimal.ZERO;
        BigDecimal totalExpenses = BigDecimal.ZERO;

        List<Transaction> transactions =
                transactionDAO.getAllTransactions();

        for (Transaction transaction : transactions) {

            if ("INCOME".equalsIgnoreCase(transaction.getType())) {
                totalIncome = totalIncome.add(
                        transaction.getAmount()
                );

            } else if ("EXPENSE".equalsIgnoreCase(transaction.getType())) {
                totalExpenses = totalExpenses.add(
                        transaction.getAmount()
                );
            }
        }

        BigDecimal balance = totalIncome.subtract(totalExpenses);

        incomeAmountLabel.setText(
                "$" + totalIncome.setScale(
                        2, java.math.RoundingMode.HALF_UP
                ).toPlainString()
        );

        expensesAmountLabel.setText(
                "$" + totalExpenses.setScale(
                        2, java.math.RoundingMode.HALF_UP
                ).toPlainString()
        );

        balanceAmountLabel.setText(
                "$" + balance.setScale(
                        2, java.math.RoundingMode.HALF_UP
                ).toPlainString()
        );
    }

    // Create placeholder sections
    private JPanel createPlaceholder(String title) {
        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(backgroundColor);

        JLabel label = new JLabel(title + " - Coming Soon");
        label.setFont(new Font("Arial", Font.BOLD, 28));
        label.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(label, BorderLayout.CENTER);

        return panel;
    }
}
