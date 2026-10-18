package com.automation.hooks;

import io.cucumber.java.BeforeAll;
import utils.TokenManager;
import utils.XrayUploader;

/**
 * Antes había DOS shutdown hooks (uno por framework) subiendo a Xray dos veces.
 * Ahora hay uno solo, registrado una vez al iniciar la ejecución (@BeforeAll).
 * El shutdown hook corre cuando el JSON del reporte ya se escribió.
 */
public class GlobalHooks {

    @BeforeAll
    public static void registrarSubidaAXray() {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                Thread.sleep(2000);
                TokenManager.clearAll();
                XrayUploader.uploadReport();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }));
    }
}
