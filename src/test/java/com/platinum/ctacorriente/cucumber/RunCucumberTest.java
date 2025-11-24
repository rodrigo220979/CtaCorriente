/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.platinum.ctacorriente.cucumber;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.platinum.ctacorriente.cucumber",
        plugin = {
                "pretty",
                "junit:target/cucumber-report.xml"
        },
        publish = false
)
public class RunCucumberTest {
    // No es necesario agregar código aquí;
    // Cucumber + JUnit usarán esta clase como punto de entrada.
}