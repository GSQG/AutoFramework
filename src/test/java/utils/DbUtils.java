package utils;

import java.sql.*;

public class DbUtils {

    private static Connection connection;

    public static void connect(String dbType) {
        try {
            String url = ConfigReader.get("db.url." + dbType);
            String user = ConfigReader.get("db.user." + dbType);
            String pass = ConfigReader.get("db.pass." + dbType);

            connection = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Conexión establecida con " + dbType);
        } catch (SQLException e) {
            throw new RuntimeException("Error conectando a BD: " + e.getMessage());
        }
    }

    public static String getData(String query, String columnName) {
        String value = null;
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            if (rs.next()) {
                value = rs.getString(columnName);
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return value;
    }
}