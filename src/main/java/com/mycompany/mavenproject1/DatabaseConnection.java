package com.mycompany.mavenproject1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:derby://localhost:1527/Khaled";
    private static final String USER = "khaled";
    private static final String PASSWORD = "1234";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            System.out.println("Attempting to connect to: " + URL);
          /**/  Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connection successful!");
            return conn;
        } catch (ClassNotFoundException e) {
            System.err.println("Derby driver not found in classpath");
            throw new SQLException("Derby JDBC Driver not found", e);
        }
    }
}

