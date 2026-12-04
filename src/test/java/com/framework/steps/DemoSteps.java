package com.framework.steps;

import com.framework.hooks.ConfigHolder;
import com.framework.hooks.DriverManager;
import com.framework.poms.WebActions;
import com.framework.models.UserModel;
import com.framework.poms.POMDemo;
import com.framework.poms.POMInventory;
import com.framework.poms.POMLogin;
import com.framework.tasks.LoginTask;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

public class DemoSteps {

    private WebActions lib;

    private POMDemo demo;
    private LoginTask loginTask;
    private POMLogin pomLogin;
    private POMInventory pomInventory;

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
     * TEST 01 - Validación pantalla principal
     */
    @Entonces("valido diferentes apartados de la página")
    public void validarApartados() {
        demo.assertScreen();
    }

    /**
     * TEST 02 y TEST 03 - Login
     */
    @Cuando("inicio sesión con el usuario {string} y contraseña {string}")
    public void inicioSesion(String usuario, String password) {
        loginTask = new LoginTask();
        loginTask.loginAs(new UserModel(usuario, password));
    }

    @Entonces("valido que accedo al catálogo de productos")
    public void validoCatalogoProductos() {
        pomInventory = new POMInventory();
        pomInventory.assertScreen();
    }

    @Entonces("valido que se muestra el mensaje de error {string}")
    public void validoMensajeError(String mensajeEsperado) {
        pomLogin = new POMLogin();
        pomLogin.validateErrorMessage(mensajeEsperado);
    }
}