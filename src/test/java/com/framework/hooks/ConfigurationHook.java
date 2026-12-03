package com.framework.hooks;

import io.cucumber.java.*;
import io.qameta.allure.Allure;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;

@Slf4j
public class ConfigurationHook {

    /**
     * Se ejecuta antes de todas las pruebas. Utilizado para inicializar la configuración del framework.
     */
    @BeforeAll
    public static void beforeAll() {
        log.info("Iniciando configuración de la suite de pruebas...");
    }

    /**
     * Se ejecuta justo antes de finalizar la ejecución completa del proyecto.
     */
    @AfterAll
    public static void afterAll() {
        log.info("Finalizada la ejecución de la suite de pruebas.");
    }

    /**
     * Se ejecuta al inicio de cada escenario para levantar el navegador.
     * @param scenario El escenario a ejecutar (informado automáticamente por Cucumber).
     */
    @Before
    public void setup(Scenario scenario) {
        log.info("Iniciando escenario: {}", scenario.getName());
        DriverManager.initDriver();
    }

    /**
     * Se ejecuta al final de cada escenario para adjuntar evidencias si falla y cerrar el navegador.
     * @param scenario El escenario ejecutado.
     */
    @After
    public void teardown(Scenario scenario) {
        if (scenario.isFailed() && DriverManager.getDriver() != null) {
            log.error("Escenario fallido: {}. Guardando captura en Allure...", scenario.getName());
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Captura de error - " + scenario.getName(), new ByteArrayInputStream(screenshot));
        } else {
            log.info("Escenario completado correctamente: {}", scenario.getName());
        }
        DriverManager.quitDriver();
    }
}

