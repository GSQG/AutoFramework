package com.automation.steps.ui;

import com.automation.context.TestContext;
import core.DriverFactory;
import io.cucumber.java.PendingException;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import pages.LoginPage;
import pages.SaucePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SauceSteps {

    SaucePage saucePage = new SaucePage(DriverFactory.getDriver());
    private final TestContext ctx;

    public SauceSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @Cuando("ingreso el usuario sauce desde la variable {string}")
    public void ingresoUsuarioDesdeVariable(String variable) {
        saucePage.enterUsername(ctx.obtenerTexto(variable));
    }

    @Cuando("ingreso la contraseña sauce desde la variable {string}")
    public void ingresoContraseñaDesdeVariable(String variable) {
        saucePage.enterPassword(ctx.obtenerTexto(variable));
    }

    @Dado("que estoy en la pagina de login sauce {string}")
    public void abrirLogin(String url) {
        saucePage.open(url);
    }

    @Cuando("ingreso el usuario sauce {string}")
    public void ingresoUsuario(String user) {
        saucePage.enterUsername(user);
    }

    @Cuando("ingreso la contraseña sauce {string}")
    public void ingresoContraseña(String pass) {
        saucePage.enterPassword(pass);
    }

    @Cuando("selecciono el boton Login Sauce")
    public void seleccionoElBotonLoginSauce() {
        saucePage.clickLogin();
    }

    @Entonces("valido que ingreso correctamente en sauce")
    public void validoIngresoSauce() {
        saucePage.validoIngresoSauce();
        assertTrue(DriverFactory.getDriver().getTitle().contains("Swag Labs"));
    }

    @Cuando("selecciono el producto Sauce Labs Bike Light'")
    public void seleccionoElProductoSauceLabsBikeLight() {
        saucePage.seleccionoElProductoSauceLabsBikeLight();
    }

    @Y("selecciono agregar carro")
    public void seleccionoAgregarCarro() {
        saucePage.seleccionoAgregarCarro();
    }

    @Y("selecciono checkout")
    public void seleccionoCheckout() {
        saucePage.seleccionoCheckout();
    }

    @Y("escribo mi nombre {string}")
    public void escriboMiNombre(String arg0) {
        saucePage.escriboMiNombre(arg0);
    }

    @Y("escribo mi Apellido {string}")
    public void escriboMiApellido(String arg0) {
        saucePage.escriboMiApellido(arg0);
    }

    @Y("escribo mi ZipPostal {string}")
    public void escriboMiZipPostal(String arg0) {
        saucePage.escriboMiZipPostal(arg0);
    }

    @Entonces("selecciono continuar")
    public void SeleccionoContinuar() {
        saucePage.SeleccionoContinuar();
    }
}