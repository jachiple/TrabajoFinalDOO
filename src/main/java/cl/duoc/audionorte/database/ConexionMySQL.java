package cl.duoc.audionorte.database;

import cl.duoc.audionorte.excepciones.PersistenciaException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySQL {

    private static final String URL = "";
    private static final String USUARIO = "";
    private static final String CLAVE = "";

    private ConexionMySQL(){}

    public static Connection getConnection(){
        try {
            return DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (SQLException e) {
            throw new PersistenciaException("No es posible establecer conexion con la BD", e);
        }
    }

}
