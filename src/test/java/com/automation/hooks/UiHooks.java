package com.automation.hooks;

import core.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Hooks SOLO para escenarios @ui: abre/cierra Chrome y toma screenshots.
 * Con el tag, los escenarios @api nunca abren un navegador.
 */
public class UiHooks {

    @Before(value = "@ui", order = 10)
    public void setup(Scenario scenario) {
        System.out.println("Iniciando escenario UI: " + scenario.getName());
        DriverFactory.getDriver();
    }

    @AfterStep("@ui")
    public void takeScreenshot(Scenario scenario) {
        if (DriverFactory.hasDriver()) {
            try {
                byte[] screenshot = DriverFactory.takeScreenshot();
                scenario.attach(screenshot, "image/png", "Screenshot del paso");
            } catch (Exception e) {
                System.err.println("Error al tomar screenshot: " + e.getMessage());
            }
        }
    }

    @After(value = "@ui", order = 10)
    public void teardown(Scenario scenario) {
        if (scenario.isFailed() && DriverFactory.hasDriver()) {
            try {
                byte[] screenshot = DriverFactory.takeScreenshot();
                scenario.attach(screenshot, "image/png", "Screenshot FALLIDO");
            } catch (Exception e) {
                System.err.println("Error al tomar screenshot del fallo: " + e.getMessage());
            }
        }
        DriverFactory.quit();
        System.out.println("Finalizado UI: " + scenario.getName() + " - " + scenario.getStatus());
    }
}
