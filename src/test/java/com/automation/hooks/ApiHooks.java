package com.automation.hooks;

import core.ApiConfig;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Hooks SOLO para escenarios @api. Sin el tag, se ejecutarían también en los @ui
 * (y al revés), que era el conflicto principal al juntar los dos frameworks.
 */
public class ApiHooks {

    @Before(value = "@api", order = 10)
    public void setup(Scenario scenario) {
        System.out.println("Iniciando escenario API: " + scenario.getName());
        ApiConfig.clearLastResponse();
    }

    @After(value = "@api", order = 10)
    public void tearDown(Scenario scenario) {
        System.out.println("Finalizado API: " + scenario.getName() + " - " + scenario.getStatus());
    }
}
