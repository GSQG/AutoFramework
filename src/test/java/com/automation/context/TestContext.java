package com.automation.context;

import java.util.HashMap;
import java.util.Map;

/**
 * Estado compartido DENTRO de un escenario (PicoContainer crea una instancia nueva por
 * escenario y la inyecta por constructor en cada clase de steps/hooks que la pida).
 * Sirve para pasar datos de un step API a un step UI: guardar("token", ...) / obtener("token").
 */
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
