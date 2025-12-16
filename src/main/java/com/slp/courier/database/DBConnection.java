package com.slp.courier.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    
    // 1. Database Credentials
    // Make sure '3306' matches your port and 'slp_courier_db' matches your SQL script
    private static final String URL = "jdbc:mysql://localhost:3306/slp_courier_db"; 
    private static final String USER = "root";
    private static final String PASSWORD = "1234"; // <--- CHANGE THIS to "1234" (or your password)

    // 2. The Method Everyone Calls
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            return con;
        } catch (Exception e) {
            System.err.println("Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
    
    // 3. Test Runner
    public static void main(String[] args) {
        if (getConnection() != null) {
            System.out.println("✅ SUCCESS! Connected to the Database.");
        } else {
            System.out.println("❌ FAILED. Check your password or port.");
        }
    }
}