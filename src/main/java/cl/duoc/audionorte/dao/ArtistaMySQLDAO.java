package cl.duoc.audionorte.dao;

import cl.duoc.audionorte.database.ConexionMySQL;
import cl.duoc.audionorte.excepciones.PersistenciaException;
import cl.duoc.audionorte.modelo.Artista;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ArtistaMySQLDAO implements  ArtistaDAO{

    private static Artista convertir(ResultSet rs) throws SQLException {

        String codigo = rs.getString("codigo");
        String nombre = rs.getString("nombre");
        String correo = rs.getString("correo");

        Artista a;
        return new Artista(codigo, nombre, correo);
    }

    @Override
    public List<Artista> listarArtistas() {

        List<Artista> lista = new ArrayList<Artista>();

        String sql = "SELECT * FROM artista ORDER BY codigo";

        try (Connection c = ConexionMySQL.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()
        ){

            while (rs.next()){
                lista.add(convertir(rs));
            }


        } catch (SQLException e) {
            throw new PersistenciaException("ERROR al consultar la BD!! "+e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public void insertar(Artista artista) {

        String sql = "INSERT INTO artista "+
                "(codigo, nombre, correo)"+
                "VALUES (?,?,?)";

        try (Connection c = ConexionMySQL.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setString(1, artista.getCodigo());
            ps.setString(2, artista.getNombre());
            ps.setString(3, artista.getCorreo());

            if(ps.executeUpdate() == 0) throw new PersistenciaException("No se pudo ingresar artista!!");
        } catch (SQLException e) {
            throw new PersistenciaException("ERROR al insertar artista en la BD!! "+e.getMessage(), e);
        }
    }
}
