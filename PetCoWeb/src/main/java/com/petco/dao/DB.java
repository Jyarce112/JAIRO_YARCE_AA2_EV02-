package com.petco.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
    // Ajusta tu configuración de base de datos
    private static final String URL  = "jdbc:mysql://localhost:3306/base_completa";
    private static final String USER = "root";
    private static final String PASS = "1234";

    static {
        try {
            // Driver MySQL 8+
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se encontró el driver JDBC", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}