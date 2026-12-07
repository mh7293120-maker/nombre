/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.personalfinance.view;
import java.awt.*;
import javax.swing.*;
/**
 *
 * @author marti
 */
public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    private final Color backgroundColor = new Color(245, 247, 250);
    private final Color sidebarColor = new Color(31, 41, 55);
    private final Color accentColor = new Color(37, 99, 235);

    public LoginFrame() {

        setTitle("Personal Finance Manager - Login");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(backgroundColor);

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(sidebarColor);
        header.setPreferredSize(new Dimension(450, 150));

        JLabel title = new JLabel("MY FINANCES");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitle = new JLabel("Personal Finance Manager");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        header.add(title);
        header.add(subtitle);

        // Login form
        JPanel form = new JPanel(new GridLayout(7, 1, 10, 10));
        form.setBackground(backgroundColor);
        form.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));

        JLabel welcome = new JLabel("Welcome back!");
        welcome.setFont(new Font("Arial", Font.BOLD, 24));
        welcome.setForeground(sidebarColor);

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 15));

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton loginButton = new JButton("SIGN IN");
        loginButton.setBackground(accentColor);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 15));
        loginButton.setFocusPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        loginButton.addActionListener(e -> login());

        form.add(welcome);
        form.add(userLabel);
        form.add(txtUsername);
        form.add(passwordLabel);
        form.add(txtPassword);
        form.add(new JLabel(""));
        form.add(loginButton);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(form, BorderLayout.CENTER);

        add(mainPanel);
    }

    private void login() {

        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        // Demo credentials
        if (username.equals("admin") &&
            password.equals("123")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Welcome to Personal Finance Manager!"
            );

            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Incorrect username or password.",
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE
            );

                txtPassword.setText("");
        }
    }
}
