package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Una sola ConfigReader (antes había una por framework).
 * Prioridad: variable de entorno (db.url.mysql -> DB_URL_MYSQL) > config.properties.
 * Si no existe config.properties no revienta: usa solo variables de entorno (útil en CI).
 */
public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try (FileInputStream input = new FileInputStream("src/test/resources/config.properties")) {
            properties.load(input);
        } catch (IOException e) {
            System.out.println("Nota: No se encontró config.properties, se usarán variables de entorno.");
        }
    }

    public static String get(String key) {
        String value = System.getenv(key.toUpperCase().replace(".", "_"));
        if (value == null) {
            value = properties.getProperty(key);
        }
        return value;
    }

    public static String get(String key, String defaultValue) {
        String value = get(key);
        return value != null ? value : defaultValue;
    }
}
