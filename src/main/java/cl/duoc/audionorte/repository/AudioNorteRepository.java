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
                throw new ValidacionException("Ya existe una orden con ese codigo: " + orden.getCodigo());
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

    public List<OrdenAudio> buscarOrdenes(String busqueda) {
        if(busqueda == null || busqueda.isBlank()){
            return  listarOrdenes();
        }
        List<OrdenAudio> resultado = new ArrayList<OrdenAudio>();
        busqueda = busqueda.toLowerCase().trim(); // se limpia el string y se transforma a minuscula

        for (OrdenAudio orden : listarOrdenes()){
            //Revisamos si la orden contiene parte del codigo o nombre del artista
            //EJ: busqueda = AUD-000   y (Orden codigo = AUD-0001) se hace el match de datos
            if(orden.getCodigo().toLowerCase().contains(busqueda) ||
                    orden.getArtista().getNombre().toLowerCase().contains(busqueda)) {
                resultado.add(orden);
            }
        }
        return resultado;
    }

    public void actualizarOrden(OrdenAudio orden) {
        if (orden == null){
            throw new ValidacionException("ERROR! orden invalida");
        }
        ordenAudioDAO.actualizar(orden);
        ordenes.clear();
        ordenes.addAll(ordenAudioDAO.listarOrdenes());
    }

    public void eliminarOrden(String codigo) {
        OrdenAudio encontrada = null;
        for (OrdenAudio orden : ordenes) {
            if (orden.getCodigo().equalsIgnoreCase(codigo)) {
                encontrada = orden;
                break;
            }
        }
        if (encontrada != null) {
            ordenAudioDAO.eliminar(encontrada.getId());
            ordenes.remove(encontrada);
        } else {
            throw new ValidacionException("No se encontró la orden con código: " + codigo);
        }
    }

    public void avanzarEstado(String codigo) {

        if(codigo == null || codigo.isBlank()){
            throw new ValidacionException("ERROR! codigo invalido.");
        }

        //Una flag :D
        boolean encontrado = false;

        for(OrdenAudio orden : listarOrdenes()) {
            if (orden.getCodigo().equals(codigo)) {

                orden.avanzarEstado();
                ordenAudioDAO.actualizar(orden);
                listarOrdenes();

                //Si lo encuentra la bandera pasa a true y
                //se rompe el ciclo
                encontrado = true;
                break;
            }
        }
        if(!encontrado){
            throw new ValidacionException("No se encontro la orden con codigo: "+codigo);
        }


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

    public boolean existeOrden(OrdenAudio orden){

        for(OrdenAudio o : listarOrdenes()){
            if (o.getCodigo().equals(orden.getCodigo())){
                return true;
            }
        }
        return false;
    }

}