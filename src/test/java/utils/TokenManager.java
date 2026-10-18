package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class TokenManager {

    private static final Map<String, String> tokenCache = new HashMap<>();

    public static String getToken(String plataforma) {
        if (tokenCache.containsKey(plataforma)) {
            System.out.println("[TokenManager] Reutilizando token para: " + plataforma);
            return tokenCache.get(plataforma);
        }

        String token = login(plataforma);
        tokenCache.put(plataforma, token);
        return token;
    }

    public static void refreshToken(String plataforma) {
        tokenCache.remove(plataforma);
        getToken(plataforma);
    }

    public static void clearAll() {
        tokenCache.clear();
    }

    private static String login(String plataforma) {
        return switch (plataforma.toLowerCase()) {
            case "auth"  -> loginAuth();
            case "azure"   -> loginAzure();
            case "erp"     -> loginErp();
            default        -> throw new IllegalArgumentException(
                    "Plataforma desconocida: " + plataforma);
        };
    }

    private static String loginAuth() {
        String url      = ConfigReader.get("Auth.auth.url");
        String username = ConfigReader.get("Auth.user");
        String password = ConfigReader.get("Auth.pass");

        Response res = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body("{\"username\":\"" + username + "\",\"password\":\"" + password + "\"}")
                .when()
                .post(url)
                .then()
                .statusCode(200)
                .extract().response();
        System.out.println("STATUS: " + res.statusCode());
        String token = res.jsonPath().getString("accessToken");
        if (token == null || token.isBlank()) {
            throw new RuntimeException(
                    "No se pudo extraer accessToken de la respuesta: "
                            + res.asPrettyString()
            );
        }
        System.out.println("[TokenManager] Token Auth obtenido OK");
        return "Bearer " + token;
    }

    private static String loginAzure() {
        String tokenUrl  = ConfigReader.get("azure.token.url");
        String clientId  = ConfigReader.get("azure.client.id");
        String clientSecret = ConfigReader.get("azure.client.secret");
        String scope     = ConfigReader.get("azure.scope");

        Response res = RestAssured
                .given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("grant_type",    "client_credentials")
                .formParam("client_id",      clientId)
                .formParam("client_secret",  clientSecret)
                .formParam("scope",          scope)
                .when()
                .post(tokenUrl)
                .then()
                .statusCode(200)
                .extract().response();

        String token = res.jsonPath().getString("access_token");
        System.out.println("[TokenManager] Token Azure obtenido OK");
        return "Bearer " + token;
    }

    private static String loginErp() {
        String apiKey = ConfigReader.get("erp.api.key");
        return "ApiKey " + apiKey;
    }
}