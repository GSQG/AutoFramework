package com.automation.hooks;

import io.cucumber.java.BeforeAll;
import utils.TokenManager;
import utils.XrayUploader;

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
