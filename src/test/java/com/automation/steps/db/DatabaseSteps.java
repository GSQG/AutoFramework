package com.automation.steps.db;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.jupiter.api.Assertions;
import utils.DbUtils;

/**
 * Steps de BD compartidos: se pueden usar desde escenarios @api y @ui.
 * Usan DbUtils (config-driven: db.url.<tipo>, db.user.<tipo>, db.pass.<tipo>).
 */
public class DatabaseSteps {

    @Dado("que conecto a la base de datos {string}")
    public void conectarBD(String motor) {
        DbUtils.connect(motor);
    }

    @Entonces("valido que el usuario {string} existe en la tabla usuarios")
    public void validarUsuarioEnBD(String username) {
        validar(username, "usuarios");
    }

    @Y("valido en la base de datos {string} que el usuario {string} existe en la tabla {string}")
    public void validarEnBd(String dbType, String user, String tabla) {
        DbUtils.connect(dbType);
        validar(user, tabla);
    }

    private void validar(String username, String tabla) {
        String query = "SELECT username FROM " + tabla + " WHERE username = '" + username + "'";
        String resultado = DbUtils.getData(query, "username");
        Assertions.assertEquals(username, resultado, "El usuario no se encontró en la BD");
    }
}
