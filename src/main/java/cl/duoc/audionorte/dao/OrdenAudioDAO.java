package cl.duoc.audionorte.dao;

import cl.duoc.audionorte.modelo.OrdenAudio;

import java.sql.SQLException;
import java.util.List;

public interface OrdenAudioDAO {
    List<OrdenAudio> listarOrdenes();
    void insertar(OrdenAudio orden);
    void actualizar(OrdenAudio orden);
    void eliminar(int id);
}
