package com.automation.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

/**
 * UN solo runner para API + UI.
 * El glue es el paquete raíz "com.automation": Cucumber escanea steps/api, steps/ui,
 * steps/db y hooks. Los plugins y los tags viven en junit-platform.properties / pom.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.automation")
public class TestRunner {
}
