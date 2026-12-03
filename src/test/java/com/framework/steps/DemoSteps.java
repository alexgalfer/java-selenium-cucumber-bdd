package com.framework.steps;

import com.framework.hooks.ConfigHolder;
import com.framework.hooks.DriverManager;
import com.framework.poms.POMDemo;
import com.framework.poms.WebActions;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

public class DemoSteps {

    private WebActions lib;
    private POMDemo demo;

    /**
     * Antecedentes
     */
    @Dado("que accedo a la pagina de inicio")
    public void accederPaginaInicio() {
        lib = new WebActions(DriverManager.getDriver());
        lib.maximizeWindow();
        lib.navigateTo(ConfigHolder.get().getRunEnvironmentUrl("demo"));
    }

    @Entonces("valido que estoy en la página principal")
    public void validacionPaginaPrincipal() {
        demo = new POMDemo();
        demo.assertScreen();
    }

    /**
     * TEST 01
     */
    @Entonces("valido diferentes apartados de la página")
    public void validarApartados() {
        demo.assertScreen();
    }
}