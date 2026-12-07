package cl.duoc.audionorte.database;

import cl.duoc.audionorte.excepciones.PersistenciaException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySQL {

    private static final String URL = obtenerConfiguracion(
            "AUDIONORTE_DB_URL", "jdbc:mysql://localhost:3306/audionorte");
    private static final String USUARIO = obtenerConfiguracion(
            "AUDIONORTE_DB_USER", "admin_audionorte");
    private static final String CLAVE = obtenerConfiguracion(
            "AUDIONORTE_DB_PASSWORD", "");

    private ConexionMySQL(){}

    private static String obtenerConfiguracion(String nombre, String valorPorDefecto) {
        String valor = System.getenv(nombre);
        return valor == null || valor.isBlank() ? valorPorDefecto : valor;
    }

    public static Connection getConnection(){
        try {
            return DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (SQLException e) {
            throw new PersistenciaException("No es posible establecer conexion con la BD", e);
        }
    }

}
