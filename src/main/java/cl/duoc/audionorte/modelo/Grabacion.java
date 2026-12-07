package cl.duoc.audionorte.modelo;

import cl.duoc.audionorte.excepciones.ValidacionException;

public final class Grabacion extends OrdenAudio implements Resumible {
    private int pistas;
    private String formato;

    public Grabacion(String codigo, String descripcion, int cantidadSesiones, Artista artista, String formato, int pistas) {
        super(codigo, descripcion, cantidadSesiones, artista);
        setFormato(formato);
        setPistas(pistas);
    }

    //GETTERS

    public int getPistas() {
        return pistas;
    }

    public String getFormato() {
        return formato;
    }


    //SETTERS

    public void setPistas(int pistas) {
        if(this.getEstadoOrden().equals("FINALIZADA")) throw new IllegalStateException("Orden ya esta finalizada!!");
        if(pistas >500 ||pistas <1) throw new ValidacionException("Pistas deben ser entre (1-500).");
        this.pistas=pistas;
    }

    public void setFormato(String formato) {
        if(this.getEstadoOrden().equals("FINALIZADA")) throw new IllegalStateException("Orden ya esta finalizada!!");
        if(formato == null || !formato.equals("Mono") && !formato.equals("Estereo")){
            throw new ValidacionException("Formato invalido!!");
        }
        this.formato=formato;
    }

    //METODOS

    @Override
    public double calcularValor() {
        double tarifa;

        if(this.formato.equals("Mono")){
            tarifa=50;
        }else tarifa=150;

        return this.getCantidadSesiones()*pistas*tarifa;
    }

    @Override
    public String obtenerResumen() {
        return "Codigo: "+this.getCodigo()+
                ", Desc: "+this.getDescripcion()+
                ", Formato: "+this.formato+
                ", Pistas: "+this.pistas+
                ", Sesiones: "+this.getCantidadSesiones()+
                ", Artista: "+this.getArtista().getCodigo()+
                ", Valor $"+this.calcularValor()+
                ", Estado: "+this.getEstadoOrden();
    }
}
