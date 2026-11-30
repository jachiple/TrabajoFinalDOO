package cl.duoc.audionorte.repository;

import cl.duoc.audionorte.dao.ArtistaDAO;
import cl.duoc.audionorte.dao.ArtistaMySQLDAO;
import cl.duoc.audionorte.dao.OrdenAudioDAO;
import cl.duoc.audionorte.dao.OrdenAudioMySQLDAO;
import cl.duoc.audionorte.excepciones.ValidacionException;
import cl.duoc.audionorte.modelo.Artista;
import cl.duoc.audionorte.modelo.OrdenAudio;

import java.util.ArrayList;
import java.util.List;

public class AudioNorteRepository {
    private final OrdenAudioDAO ordenAudioDAO;
    private final ArtistaDAO artistaDAO;

    private final List<OrdenAudio> ordenes;
    private final List<Artista> artistas;

    public AudioNorteRepository() {
        this.ordenAudioDAO = new OrdenAudioMySQLDAO();
        this.artistaDAO = new ArtistaMySQLDAO();

        //con esto cuando se inicia se deberian cargar los datos de mysql
        //REVISAR !!!
        this.ordenes = new ArrayList<>(ordenAudioDAO.listarOrdenes());
        this.artistas = new ArrayList<>(artistaDAO.listarArtistas());

    }

    //Antes de registrar, verificamos que no sea nulo y sea un codigo nuevo
    public void registrarOrden(OrdenAudio orden) {
        if (orden == null) {
            throw new ValidacionException("ERROR! La orden no puede ser nula");
        }
        for (OrdenAudio existente : ordenes) {
            if (existente.getCodigo().equalsIgnoreCase(orden.getCodigo())) {
                throw new ValidacionException("ERROR! Ya existe una orden con ese codigo: " + orden.getCodigo());
            }
        }
        ordenAudioDAO.insertar(orden);
        ordenes.clear(); //Con esto no duplicamos elementos REVISAR!!
        ordenes.addAll(ordenAudioDAO.listarOrdenes()); // Ahora despues del clear traemos TODAS las ordenes y llena la lista
    }

    public List<OrdenAudio> listarOrdenes() {
        ordenes.clear();
        ordenes.addAll(ordenAudioDAO.listarOrdenes());
        return new ArrayList<>(ordenes);
    }

    public List<OrdenAudio> buscarOrdenes(String criterio) {
        return null;
    }

    public void actualizarOrden(OrdenAudio orden) {

    }

    public void eliminarOrden(String codigo) {

    }

    public void avanzarEstado(String codigo) {

    }


    //NOTA: orden audio necesita a artista,
    public void registrarArtista(Artista artista) {
        if (artista == null) {
            throw new ValidacionException("El artista no puede ser nulo.");
        }
        for (Artista existente : artistas) {
            if (existente.getCodigo().equalsIgnoreCase(artista.getCodigo())) {
                throw new ValidacionException("Ya existe un artista con el código: " + artista.getCodigo());
            }
        }
        artistaDAO.insertar(artista);
        artistas.add(artista);
    }


    public List<Artista> listarArtistas() {
        artistas.clear();
        artistas.addAll(artistaDAO.listarArtistas());
        return new ArrayList<>(artistas);

    }

    public int obtenerCantidadTotal() {
        return listarOrdenes().size();
    }

    public long obtenerValorTotal() {
        long total = 0;  //Se usa long porque permites más numeros que un int
        for (OrdenAudio orden : listarOrdenes()) {
            total += orden.calcularValor(); 
        }
        return total;
    }

}
