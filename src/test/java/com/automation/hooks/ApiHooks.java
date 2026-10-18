package com.automation.hooks;

import core.ApiConfig;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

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
