package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Ruta del servidor + nombre de la base de datos
    private static final String URL = "jdbc:mysql://localhost:3306/bicicletas";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    /**
     * Método para obtener la conexión a la base de datos
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
