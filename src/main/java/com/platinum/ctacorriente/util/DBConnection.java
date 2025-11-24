/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.platinum.ctacorriente.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // TODO: ajusta estos datos a tu instalación de MySQL
    private static final String URL =
            "jdbc:mysql://localhost:3306/Cuentas_clientes?useSSL=false&serverTimezone=America/Santiago";
    private static final String USER = "root";
    private static final String PASSWORD = "tu_password_aqui";

    static {
        try {
            // Cargar driver de MySQL (conector moderno)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // En un proyecto real usaríamos logging
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}