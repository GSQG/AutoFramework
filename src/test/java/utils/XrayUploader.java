package utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import java.io.File;

/**
 * Una sola XrayUploader. Lee la ruta del JSON desde config (xray.report.path), que debe
 * coincidir con el plugin json: de junit-platform.properties.
 * Si faltan credenciales o el reporte, se salta sin romper la ejecución.
 */
public class XrayUploader {

    public static void uploadReport() {
        String clientId = ConfigReader.get("xray.client.id");
        String clientSecret = ConfigReader.get("xray.client.secret");
        String reportPath = ConfigReader.get("xray.report.path", "target/cucumber-reports/cucumber.json");

        if (clientId == null || clientSecret == null || clientId.startsWith("TU_")) {
            System.err.println("XRAY SKIPPED: no hay credenciales configuradas (xray.client.id / xray.client.secret)");
            return;
        }

        File report = new File(reportPath);
        if (!report.exists()) {
            System.err.println("XRAY SKIPPED: no se encontró el reporte en: " + reportPath);
            return;
        }

        try {
            System.out.println("Autenticando en Xray...");
            // Xray devuelve el token como string JSON entre comillas
            String token = RestAssured.given()
                    .contentType(ContentType.JSON)
                    .body("{ \"client_id\": \"" + clientId + "\", \"client_secret\": \"" + clientSecret + "\" }")
                    .post("https://xray.cloud.getxray.app/api/v2/authenticate")
                    .then()
                    .statusCode(200)
                    .extract().body().asString().replace("\"", "");

            System.out.println("Subiendo resultados a Jira...");
            RestAssured.given()
                    .header("Authorization", "Bearer " + token)
                    .contentType("application/json")
                    .body(report)
                    .post("https://xray.cloud.getxray.app/api/v2/import/execution/cucumber")
                    .then()
                    .statusCode(200);

            System.out.println("Reporte subido a Xray exitosamente");
        } catch (Exception e) {
            System.err.println("Error subiendo a Xray: " + e.getMessage());
        }
    }
}
