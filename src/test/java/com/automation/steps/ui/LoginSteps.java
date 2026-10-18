package com.automation.steps.ui;

import core.DriverFactory;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {

    LoginPage login = new LoginPage(DriverFactory.getDriver());

    @Dado("que estoy en la pagina de login {string}")
    public void abrirLogin(String url) {
        login.open(url);
    }

    @Cuando("ingreso el usuario {string}")
    public void ingresoUsuario(String user) {
        login.enterUsername(user);
    }

    @Cuando("ingreso la contraseña {string}")
    public void ingresoContraseña(String pass) {
        login.enterPassword(pass);
    }

    @Entonces("valido que ingreso correctamente")
    public void validoIngreso() {
        assertTrue(DriverFactory.getDriver().getTitle().contains("Dashboard"));
    }

    @Cuando("selecciono el boton Login ")
    public void seleccionoElBotonLogin() {
        login.clickLogin();
    }
}