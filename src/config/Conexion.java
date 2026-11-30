package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String HOST = "192.168.0.14";
    private static final String PUERTO = "5432";
    private static final String BD = "practica8";
    private static final String USER = "postgres";
    private static final String PASS = "equipo4";
    private static final String URL = "jdbc:postgresql://" + HOST + ":" + PUERTO + "/" + BD;

    public static Connection getConexion() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontro el driver JDBC de PostgreSQL", e);
        }
    }
}