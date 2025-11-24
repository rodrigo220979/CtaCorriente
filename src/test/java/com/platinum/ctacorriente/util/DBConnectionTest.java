/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.platinum.ctacorriente.util;

/**
 *
 * @author panch
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Assume;

public class DBConnectionTest {

    /**
     * Prueba que la conexión a la base de datos Cuentas_clientes se establece correctamente.
     * Si la BD no está disponible (por ejemplo, MySQL apagado),
     * el test se omite usando JUnit Assume.
     */
    @Test
    public void testConexionExitosa() throws Exception {
        try (Connection cn = DBConnection.getConnection()) {
            assertNotNull("La conexión no debería ser null", cn);
            assertFalse("La conexión no debería estar cerrada", cn.isClosed());
        } catch (SQLException ex) {
            // Si no hay BD disponible, no marcamos error: omitimos el test
            Assume.assumeNoException("Base de datos no disponible en este entorno de ejecución", ex);
        }
    }

    /**
     * Prueba que, con credenciales incorrectas, la conexión falle
     * lanzando una SQLException.
     */
    @Test(expected = SQLException.class)
    public void testConexionFallida() throws Exception {
        // Ajusta el usuario / password a algo incorrecto para forzar el error.
        String badUrl = "jdbc:mysql://localhost:3306/Cuentas_clientes?useSSL=false&serverTimezone=America/Santiago";
        String badUser = "rodrigo_gonzalez";
        String badPass = "123456";

        // Este getConnection debe lanzar SQLException para que el test pase
        DriverManager.getConnection(badUrl, badUser, badPass);
    }
}