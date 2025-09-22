package com.asset;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {
    
    // Replace these with your database details
    private static final String URL = "jdbc:mysql://localhost:3306/asset_lease_management"; // Your DB name
    private static final String USER = "root";          // Your MySQL username
    private static final String PASSWORD = "dinesh";  // Your MySQL password

    // Method to get connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}