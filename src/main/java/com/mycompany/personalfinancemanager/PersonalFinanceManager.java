/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.personalfinancemanager;
import com.personalfinance.database.DatabaseConnection;
import com.personalfinance.view.LoginFrame;
import javax.swing.SwingUtilities;


public class Main {

    public static void main(String[] args) {

        DatabaseConnection.initializeDatabase();

        SwingUtilities.invokeLater(() -> {
            LoginFrame login = new LoginFrame();
            login.setVisible(true);
        });
    }
}
