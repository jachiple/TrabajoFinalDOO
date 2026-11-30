package cl.duoc.audionorte.dao;

import cl.duoc.audionorte.database.ConexionMySQL;
import cl.duoc.audionorte.excepciones.PersistenciaException;
import cl.duoc.audionorte.excepciones.ValidacionException;
import cl.duoc.audionorte.modelo.Artista;
import cl.duoc.audionorte.modelo.Grabacion;
import cl.duoc.audionorte.modelo.Mezcla;
import cl.duoc.audionorte.modelo.OrdenAudio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrdenAudioMySQLDAO implements OrdenAudioDAO{

    //METODOS DE APOYO:
    private static final int TIPO_GRABACION=1;
    private static final int TIPO_MEZCLA=2;

    private static int tipoId(OrdenAudio orden){
        if(orden instanceof Grabacion) return TIPO_GRABACION;
        if(orden instanceof Mezcla) return TIPO_MEZCLA;
        throw new ValidacionException("Tipo de orden invalida!!");
    }

    private static OrdenAudio convertir(ResultSet rs) throws SQLException {

        int tipo = rs.getInt("id_tipo");

        String codigo=rs.getString("codigo");
        String descripcion = rs.getString("descripcion");
        int cantidadSesiones =rs.getInt("cantidad_sesiones");

        //EL ESTADO DE LA ORDEN XQ COMIENZA COMO PENDIENTE AL CREARLA
        String estadoOrden= rs.getString("estado_orden");

        //DATOS DEL ARTISTA PARA EL CONSTRUCTOR
        String codigoArtista = rs.getString("codigo_artista");
        String nombreArtista = rs.getString("nombre_artista");
        String correoArtista = rs.getString("correo_artista");

        OrdenAudio orden;
        if(tipo == TIPO_GRABACION){

            String formato = rs.getString("formato");
            int pistas = rs.getInt("pistas");
            orden = new Grabacion(codigo, descripcion, cantidadSesiones,
                    new Artista(codigoArtista, nombreArtista, correoArtista), formato, pistas);

        } else if (tipo == TIPO_MEZCLA) {
            String genero = rs.getString("genero");
            String entrega = rs.getString("entrega");
            orden = new Mezcla(codigo, descripcion, cantidadSesiones,
                    new Artista(codigoArtista, nombreArtista, correoArtista), genero, entrega);

        }else throw new PersistenciaException("Tipo de orden invalida en la BD!!");


        //LOGICA DE ESTO:
        //SE SUPONE QUE COMIENZA EN PENDIENTE, AL OBTENER LA INFO DE LA BD
        //SI VEMOS QUE ES EN_PROCESO SE AVANZA 1 VEZ PARA DARLE ESE ESTADO, SI ES FINALIZADA
        //SE AVANZA 2 VECES CON EL METODO PARA DARLE EL VALOR FINALIZADA

        if("EN_PROCESO".equals(estadoOrden)){
             orden.avanzarEstado();
        } else if ("FINALIZADA".equals(estadoOrden)) {
            orden.avanzarEstado();
            orden.avanzarEstado();
        }else if(!"PENDIENTE".equals(estadoOrden)){
            //YA VALIDAMOS QUE PUEDE SER EN PROCESO O FINALIZADA,
            //SI TAMPOCO ES PENDIENTE TIRAMOS LA EXCEPCION
            //YA QUE NO FUE NINGUNO DE LOS 3...
            throw new PersistenciaException("Estado de orden invalido en la BD!!");
        }
        orden.setId(rs.getInt("id"));
        return orden;
    }

    private static void asignar(PreparedStatement ps , OrdenAudio orden)throws SQLException {

        ps.setInt(1, tipoId(orden));
        ps.setString(2, orden.getDescripcion());
        ps.setInt(3, orden.getCantidadSesiones());
        ps.setString(4, orden.getEstadoOrden());
        ps.setString(5, orden.getArtista().getCodigo());

        if(orden instanceof  Grabacion){
            ps.setString(6, ((Grabacion) orden).getFormato());
            ps.setInt(7, ((Grabacion) orden).getPistas());
            ps.setNull(8, Types.VARCHAR);
            ps.setNull(9, Types.VARCHAR);
        } else if (orden instanceof Mezcla) {
            ps.setNull(6, Types.VARCHAR);
            ps.setNull(7, Types.NUMERIC);
            ps.setString(8, ((Mezcla) orden).getGenero());
            ps.setString(9, ((Mezcla) orden).getEntrega());
        }else throw new PersistenciaException("Tipo de orden invalida en la BD!!");
    }


    //METODOS INTERFACE:
    @Override
    public List<OrdenAudio> listarOrdenes() {

        List<OrdenAudio> lista = new ArrayList<OrdenAudio>();

        String sql = "SELECT o.*, a.nombre AS nombre_artista, a.correo AS correo_artista "+
                "FROM orden_audio o JOIN artista a "+
                "ON o.codigo_artista = a.codigo ORDER BY o.id";

        try (Connection c = ConexionMySQL.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()
        ){

            while(rs.next()){
                lista.add(convertir(rs));
            }

        } catch (SQLException e) {
            throw new PersistenciaException("ERROR al consultar ordenes en la BD!! "+e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public void insertar(OrdenAudio orden) {

        String sql ="INSERT INTO orden_audio "+
                "(id_tipo, codigo, descripcion, cantidad_sesiones, " +
                "estado_orden, codigo_artista, formato, pistas, genero, entrega) "+
                "VALUES (?,?,?,?,?,?,?,?,?,?)";

        try (Connection c = ConexionMySQL.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setInt(1, tipoId(orden));
            ps.setString(2, orden.getCodigo());
            ps.setString(3, orden.getDescripcion());
            ps.setInt(4, orden.getCantidadSesiones());
            ps.setString(5, orden.getEstadoOrden());
            ps.setString(6, orden.getArtista().getCodigo());

            if(orden instanceof  Grabacion){
                ps.setString(7, ((Grabacion) orden).getFormato());
                ps.setInt(8, ((Grabacion) orden).getPistas());
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.VARCHAR);
            } else if (orden instanceof Mezcla) {
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.INTEGER);
                ps.setString(9, ((Mezcla) orden).getGenero());
                ps.setString(10, ((Mezcla) orden).getEntrega());
            }else throw new PersistenciaException("Tipo de orden invalida en la BD!!");

            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException("No se pudo insertar la orden!!");
            }


        } catch (SQLException e) {
            throw new PersistenciaException("ERROR al insertar orden en la BD!! "+e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(OrdenAudio orden) {

        String sql = "UPDATE orden_audio SET " +
                "id_tipo=?, descripcion=?, cantidad_sesiones=?, " +
                "estado_orden=?, codigo_artista=?, formato=?, " +
                "pistas=?, genero=?, entrega=? "+
                "WHERE id=?";

        try (Connection c = ConexionMySQL.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {


            asignar(ps, orden);
            ps.setInt(10, orden.getId());

            if(ps.executeUpdate() == 0) throw new PersistenciaException("Orden (id) no encontrada: "+orden.getId());

        } catch (SQLException e) {
            throw new PersistenciaException("ERROR al actualizar orden en la BD!! "+e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) {

        String sql = "DELETE FROM orden_audio WHERE id=?";

        try (Connection  c= ConexionMySQL.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setInt(1, id);
            if(ps.executeUpdate() == 0) throw new PersistenciaException("Orden (id) no encontrada: "+id);

        } catch (SQLException e) {
            throw new PersistenciaException("ERROR al eliminar orden de la BD!! "+e.getMessage(), e);
        }
    }
}
