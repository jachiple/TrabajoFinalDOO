package cl.duoc.audionorte.dao;

import cl.duoc.audionorte.modelo.Artista;

import java.util.List;

public interface ArtistaDAO {
    //no es necesario editar ni eliminar los artistas
    List<Artista> listarArtistas();
    void insertar(Artista artista);
    void eliminar(String codigo);
}
