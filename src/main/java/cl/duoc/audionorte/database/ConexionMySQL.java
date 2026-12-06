package cl.duoc.audionorte.database;

import cl.duoc.audionorte.excepciones.PersistenciaException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySQL {

    private static final String URL = "jdbc:mysql://localhost:3306/audionorte";
    private static final String USUARIO = "admin_audionorte";
    private static final String CLAVE = "audioNorte2026";

    private ConexionMySQL(){}

    public static Connection getConnection(){
        try {
            return DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (SQLException e) {
            throw new PersistenciaException("No es posible establecer conexion con la BD", e);
        }
    }

}
