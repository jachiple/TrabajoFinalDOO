package cl.duoc.audionorte.modelo;

public abstract class OrdenAudio {
    private int id;
    private final String codigo;
    private String descripcion;
    private int cantidadSesiones;
    private EstadoOrden estado;
    private Artista artista;


    public OrdenAudio(String codigo, String descripcion, int cantidadSesiones, Artista artista) {
        if(!validarCodigo(codigo)) throw new IllegalArgumentException("Codigo formato invalido!!");

        this.codigo=codigo;
        this.estado=EstadoOrden.PENDIENTE;

        setDescripcion(descripcion);
        setCantidadSesiones(cantidadSesiones);
        setArtista(artista);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCantidadSesiones() {
        return cantidadSesiones;
    }

    public EstadoOrden getEstado() {
        return estado;
    }

    public Artista getArtista() {
        return artista;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDescripcion(String descripcion) {
        //Esto es para que no se pueda modificar si ya esta finalizada
        if(this.estado== EstadoOrden.FINALIZADA){
            throw new IllegalStateException("La orden ya esta finalizada!!");
        }

        if(descripcion == null || descripcion.isBlank()){
            throw new IllegalArgumentException("Descripcion obligatoria.");
        }
        this.descripcion=descripcion;
    }

    public void setCantidadSesiones(int cantidadSesiones) {
        if(this.estado== EstadoOrden.FINALIZADA){
            throw new IllegalStateException("La orden ya esta finalizada!!");
        }
        if(cantidadSesiones >100 || cantidadSesiones <1){
            throw new IllegalArgumentException("Cantidad de sesiones invalida.");
        }
        this.cantidadSesiones=cantidadSesiones;
    }

    public void setArtista(Artista artista) {
        if(this.estado== EstadoOrden.FINALIZADA){
            throw new IllegalStateException("La orden ya esta finalizada!!");
        }
        if(artista == null) throw new IllegalArgumentException("Artista invalido!!");
        this.artista=artista;
    }

    private boolean validarCodigo(String codigo){
        return codigo != null && codigo.matches("AUD-[0-9]{4}");
    }


    public abstract  double calcularValor();



    public void avanzarEstado(){
        //El illegalState es una excepcion que impide realizar una operacion por...
        //Ahora seria xq el estado ya esta finalizado, no se puede avanzar mas
        if(this.estado == EstadoOrden.PENDIENTE){
            this.estado=EstadoOrden.EN_PROCESO;
        }else if (this.estado==EstadoOrden.EN_PROCESO){
            this.estado= EstadoOrden.FINALIZADA;
        }else throw new IllegalStateException("La orden ya esta finalizada!!");
    }
}
