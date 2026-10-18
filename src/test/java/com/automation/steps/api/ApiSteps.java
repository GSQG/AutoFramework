package com.automation.steps.api;

import com.automation.context.TestContext;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import io.qameta.allure.Allure;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utils.TokenManager;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiSteps {

    private Response response;
    private final RequestSpecification request = given();
    private String url;
    private final TestContext ctx;

    public ApiSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @Dado("que configuro la URL {string}")
    public void configurarURL(String url) {
        this.url = url;
        Allure.addAttachment("URL configurada", "text/plain", url, "txt");
    }

    @Dado("que configuro los headers:")
    public void configurarHeaders(Map<String, String> headers) {
        headers.forEach((key, value) -> {
            request.header(key, value);
            Allure.addAttachment("Header: " + key, "text/plain", value, "txt");
        });
    }

    @Dado("que configuro los query parameters:")
    public void configurarQueryParams(Map<String, String> queryParams) {
        queryParams.forEach((key, value) -> {
            request.queryParam(key, value);
            Allure.addAttachment("Query Param: " + key, "text/plain", value, "txt");
        });
    }

    @Dado("que configuro el body request:")
    public void configurarBody(String body) {
        request.body(body);
        Allure.addAttachment("Request Body", "application/json", body, "json");
    }

    @Cuando("realizo una petición GET")
    public void realizarGet() {
        response = request.when().get(url);
        guardarEvidencia("GET");
    }

    @Cuando("realizo una petición POST")
    public void realizarPost() {
        response = request.when().post(url);
        guardarEvidencia("POST");
    }

    @Cuando("realizo una petición PUT")
    public void realizarPut() {
        response = request.when().put(url);
        guardarEvidencia("PUT");
    }

    @Cuando("realizo una petición DELETE")
    public void realizarDelete() {
        response = request.when().delete(url);
        guardarEvidencia("DELETE");
    }

    @Entonces("el código de respuesta debe ser {int}")
    public void validarCodigoRespuesta(int statusCode) {
        response.then().statusCode(statusCode);
        Allure.addAttachment("Status Code Validado", "text/plain",
                String.valueOf(statusCode), "txt");
    }

    @Entonces("la respuesta debe contener el campo {string} con valor {string}")
    public void validarCampoString(String campo, String valor) {
        try {
            int valorNumerico = Integer.parseInt(valor);
            response.then().body(campo, equalTo(valorNumerico));
        } catch (NumberFormatException e) {
            response.then().body(campo, equalTo(valor));
        }
        guardarValidacion("Campo: " + campo + " = " + valor);
    }

    @Entonces("la respuesta debe contener el campo {string}")
    public void validarCampoExistente(String campo) {
        response.then().body(campo, notNullValue());
        guardarValidacion("Campo existente: " + campo);
    }

    @Entonces("la respuesta debe ser un array con al menos {int} elemento")
    public void validarArraySize(int minSize) {
        response.then().body("size()", greaterThanOrEqualTo(minSize));
        guardarValidacion("Array con al menos " + minSize + " elemento(s)");
    }

    @Y("cada elemento debe contener el campo {string} con valor {string}")
    public void validarCampoEnCadaElemento(String campo, String valor) {
        List<Object> items = response.jsonPath().getList("$");
        try {
            int valorNumerico = Integer.parseInt(valor);
            for (int i = 0; i < items.size(); i++) {
                response.then().body(campo + "[" + i + "]", equalTo(valorNumerico));
            }
        } catch (NumberFormatException e) {
            for (int i = 0; i < items.size(); i++) {
                response.then().body(campo + "[" + i + "]", equalTo(valor));
            }
        }
        guardarValidacion("Cada elemento tiene " + campo + " = " + valor);
    }

    @Entonces("el tiempo de respuesta debe ser menor a {long} milisegundos")
    public void validarTiempoRespuesta(long tiempoMaximo) {
        response.then().time(lessThan(tiempoMaximo));
        guardarValidacion("Tiempo respuesta: " + response.getTime() + "ms");
    }

    @Entonces("guardo el valor del campo {string} como {string}")
    public void guardarValorCampo(String campo, String variable) {
        Object valor = response.jsonPath().get(campo);
        ctx.guardar(variable, valor);
        Allure.addAttachment("Variable guardada: " + variable,
                "text/plain", String.valueOf(valor), "txt");
    }

    private void guardarEvidencia(String metodo) {
        String requestInfo = "Método: " + metodo + "\n" +
                "URL: " + url + "\n" +
                "Status Code: " + response.getStatusCode() + "\n" +
                "Response Time: " + response.getTime() + "ms";

        String responseBody = response.getBody().asPrettyString();

        Allure.addAttachment("Request Info", "text/plain", requestInfo, "txt");
        Allure.addAttachment("Response Body", "application/json", responseBody, "json");
    }

    private void guardarValidacion(String validacion) {
        Allure.addAttachment("Validación exitosa", "text/plain", validacion, "txt");
    }


    @Dado("que me autentico en la plataforma {string}")
    public void autenticarEnPlataforma(String plataforma) {
        String token = TokenManager.getToken(plataforma);
        request.header("Authorization", token);
        Allure.addAttachment("Auth plataforma: " + plataforma, "text/plain",
                token.substring(0, 20) + "...", "txt");
    }

    @Dado("que refresco el token de la plataforma {string}")
    public void refrescarToken(String plataforma) {
        TokenManager.refreshToken(plataforma);
        String token = TokenManager.getToken(plataforma);
        request.header("Authorization", token);
    }
}