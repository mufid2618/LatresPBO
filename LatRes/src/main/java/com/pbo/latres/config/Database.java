package com.pbo.latres.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String URL = "jdbc:mysql://localhost:3306/todolist"; // Sesuaikan port & nama DB
    private static final String USER = "root"; // Sesuaikan user MySQL kamu
    private static final String PASSWORD = ""; // Sesuaikan password MySQL kamu

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver tidak ditemukan: " + e.getMessage());
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}