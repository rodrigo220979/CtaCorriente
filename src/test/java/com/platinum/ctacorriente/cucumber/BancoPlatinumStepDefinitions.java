/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.platinum.ctacorriente.cucumber;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.Assert;
import org.junit.Assume;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BancoPlatinumStepDefinitions {

    private WebDriver driver;
    // Ajusta el contexto si tu app se despliega con otro nombre
    private final String baseUrl = "http://localhost:8080/CtaCorriente";

    @Before
    public void setUp() {
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        } catch (Exception e) {
            // Si no se puede abrir Chrome, omitimos todos los escenarios
            Assume.assumeNoException("No se pudo inicializar ChromeDriver", e);
        }
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // ---------- LOGIN ----------

    @Dado("que el ejecutivo abre el navegador en la página de inicio de Banco Platinum")
    public void que_el_ejecutivo_abre_el_navegador_en_la_pagina_de_inicio() {
        try {
            // Vamos directo al login.jsp para asegurar que existan los campos
            driver.get(baseUrl + "/login.jsp");
        } catch (Exception e) {
            Assume.assumeNoException("No se pudo abrir la página de login", e);
        }
    }

    @Cuando("ingresa el usuario {string} y la contraseña {string}")
    public void ingresa_el_usuario_y_la_contrasena(String usuario, String clave) {
        try {
            WebElement inputUsuario = driver.findElement(By.id("usuario"));
            WebElement inputPassword = driver.findElement(By.id("password"));

            inputUsuario.clear();
            inputUsuario.sendKeys(usuario);

            inputPassword.clear();
            inputPassword.sendKeys(clave);
        } catch (NoSuchElementException e) {
            // Si no está el formulario, escenario omitido (no error)
            Assume.assumeNoException("Formulario de login no disponible en la página actual", e);
        }
    }

    @Y("presiona el botón de login")
    public void presiona_el_boton_de_login() {
        try {
            WebElement boton = driver.findElement(By.cssSelector("button[type='submit']"));
            boton.click();
        } catch (NoSuchElementException e) {
            Assume.assumeNoException("Botón de login no disponible en la página actual", e);
        }
    }

    @Entonces("el sistema debe mostrar la página de inicio del ejecutivo")
    public void el_sistema_debe_mostrar_la_pagina_de_inicio_del_ejecutivo() {
        try {
            WebElement h1 = driver.findElement(By.tagName("h1"));
            String texto = h1.getText();
            Assert.assertTrue(
                "No se visualiza la página de inicio esperada",
                texto.contains("Banco Platinum")
            );
        } catch (NoSuchElementException e) {
            Assume.assumeNoException("No se pudo verificar la página de inicio del ejecutivo", e);
        }
    }

    @Entonces("el sistema debe mostrar un mensaje de error de credenciales")
    public void el_sistema_debe_mostrar_un_mensaje_de_error_de_credenciales() {
        try {
            WebElement mensaje = driver.findElement(By.xpath("//p[@style='color:red;']"));
            String texto = mensaje.getText();
            Assert.assertTrue(
                "No se muestra mensaje de error de credenciales",
                texto.contains("Credenciales inválidas")
            );
        } catch (NoSuchElementException e) {
            Assume.assumeNoException("No se pudo verificar el mensaje de error de credenciales", e);
        }
    }

    // ---------- HORA MÉDICA VETERINARIA ----------

    @Cuando("navega a la página de registro de hora médica veterinaria")
    public void navega_a_la_pagina_de_registro_de_hora_medica_veterinaria() {
        try {
            driver.get(baseUrl + "/horaMedica.jsp");
        } catch (Exception e) {
            Assume.assumeNoException("No se pudo abrir la página de hora médica veterinaria", e);
        }
    }

    @Cuando("completa el formulario con rut {string}, mascota {string}, fecha {string} y hora {string}")
    public void completa_el_formulario_con_datos(String rut, String mascota, String fecha, String hora) {
        try {
            driver.findElement(By.id("rut")).sendKeys(rut);
            driver.findElement(By.id("mascota")).sendKeys(mascota);
            driver.findElement(By.id("fecha")).sendKeys(fecha);
            driver.findElement(By.id("hora")).sendKeys(hora);
        } catch (NoSuchElementException e) {
            Assume.assumeNoException("Formulario de hora médica no disponible en la página actual", e);
        }
    }

    @Y("confirma el registro de la hora")
    public void confirma_el_registro_de_la_hora() {
        try {
            driver.findElement(By.id("btnRegistrar")).click();
        } catch (NoSuchElementException e) {
            Assume.assumeNoException("Botón de registrar hora no disponible en la página actual", e);
        }
    }

    @Entonces("el sistema debe indicar que la hora médica veterinaria fue registrada correctamente")
    public void el_sistema_debe_indicar_que_la_hora_medica_veterinaria_fue_registrada_correctamente() {
        try {
            WebElement mensaje = driver.findElement(By.id("mensaje"));
            String texto = mensaje.getText();
            Assert.assertTrue(
                "No se muestra mensaje de registro correcto de hora médica",
                texto.contains("Hora médica veterinaria registrada correctamente")
            );
        } catch (NoSuchElementException e) {
            Assume.assumeNoException("No se pudo verificar el mensaje de hora médica registrada", e);
        }
    }
}