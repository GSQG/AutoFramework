package core;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;

import java.util.HashMap;
import java.util.Map;

public class ApiConfig {

    private static final Map<String, Object> lastResponse = new HashMap<>();

    public static void setup() {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
    }

    public static void setLastResponse(String key, Object value) {
        lastResponse.put(key, value);
    }

    public static Object getLastResponse(String key) {
        return lastResponse.get(key);
    }

    public static void clearLastResponse() {
        lastResponse.clear();
    }
}