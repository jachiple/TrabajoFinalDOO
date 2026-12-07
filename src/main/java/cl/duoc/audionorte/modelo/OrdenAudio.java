package cl.duoc.audionorte.modelo;

import cl.duoc.audionorte.excepciones.ValidacionException;

public abstract class OrdenAudio {
    private int id;
    private final String codigo;
    private String descripcion, estadoOrden;
    private int cantidadSesiones;
    private Artista artista;


    protected OrdenAudio(String codigo, String descripcion, int cantidadSesiones, Artista artista) {
        if (!validarCodigo(codigo)) throw new ValidacionException("Formato de codigo [AUD-XXXX].");
        this.codigo = codigo;

        setEstadoOrden("PENDIENTE");
        setDescripcion(descripcion);
        setCantidadSesiones(cantidadSesiones);
        setArtista(artista);
    }

    //GETTER

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCantidadSesiones() {
        return cantidadSesiones;
    }

    public String getEstadoOrden() {
        return estadoOrden;
    }

    public Artista getArtista() {
        return artista;
    }

    public int getId() {
        return id;
    }

    //SETTERS
    public void setId(int id) {
        this.id = id;
    }

    private void setEstadoOrden(String estadoOrden) {
        if (estadoOrden == null ||
                !estadoOrden.equals("PENDIENTE") &&
                        !estadoOrden.equals("EN_PROCESO") &&
                        !estadoOrden.equals("FINALIZADA")) {
            throw new ValidacionException("Estado de orden invalido!!");
        }
        this.estadoOrden = estadoOrden;
    }

    public void setDescripcion(String descripcion) {
        //Esto es para que no se pueda modificar si ya esta finalizada
        if (this.estadoOrden.equals("FINALIZADA")) throw new IllegalStateException("Orden ya esta finalizada!!");
        if (descripcion == null || descripcion.isBlank()) {
            throw new ValidacionException("Descripcion obligatoria.");
        }
        this.descripcion = descripcion;
    }

    public void setCantidadSesiones(int cantidadSesiones) {
        if (this.estadoOrden.equals("FINALIZADA")) throw new IllegalStateException("Orden ya esta finalizada!!");
        if (cantidadSesiones > 100 || cantidadSesiones < 1) {
            throw new ValidacionException("Sesiones debe ser entre (1-100).");
        }
        this.cantidadSesiones = cantidadSesiones;
    }

    public void setArtista(Artista artista) {
        if (this.estadoOrden.equals("FINALIZADA")) throw new IllegalStateException("Orden ya esta finalizada!!");
        if (artista == null) throw new ValidacionException("Artista invalido!!");
        this.artista = artista;
    }

    //VALIDACION
    private boolean validarCodigo(String codigo) {
        if (codigo != null && codigo.matches("AUD-[0-9]{4}")) {
            return true;
        }
        return false;
    }


    //METODOS
    public void avanzarEstado() {
        if ("PENDIENTE".equals(estadoOrden)) {
            this.estadoOrden = "EN_PROCESO";
        } else if ("EN_PROCESO".equals(estadoOrden)) {
            this.estadoOrden = "FINALIZADA";
        } else throw new IllegalStateException("Orden ya esta finalizada");
    }

    public abstract double calcularValor();

}