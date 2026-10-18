package com.automation.context;

import java.util.HashMap;
import java.util.Map;

public class TestContext {

    private final Map<String, Object> datos = new HashMap<>();

    public void guardar(String clave, Object valor) {
        datos.put(clave, valor);
    }

    public Object obtener(String clave) {
        if (!datos.containsKey(clave)) {
            throw new IllegalStateException("Variable no guardada en este escenario: '" + clave + "'");
        }
        return datos.get(clave);
    }

    public String obtenerTexto(String clave) {
        return String.valueOf(obtener(clave));
    }
}
