package cl.duoc.audionorte.modelo;

import cl.duoc.audionorte.validaciones.ValidacionException;

public final class Mezcla extends OrdenAudio implements Resumible {
    private String genero, entrega;

    public Mezcla(String codigo, String descripcion, int cantidadSesiones, Artista artista, String genero, String entrega) {
        super(codigo, descripcion, cantidadSesiones, artista);
        setGenero(genero);
        setEntrega(entrega);
    }

    //GETTER

    public String getGenero() {
        return genero;
    }

    public String getEntrega() {
        return entrega;
    }

    //SETTERS

    public void setGenero(String genero) {
        if(this.getEstadoOrden().equals("FINALIZADA")) throw new IllegalStateException("Orden ya esta finalizada!!");

        if(genero == null || !genero.equals("Voz") && !genero.equals("Instrumental")){
            throw new ValidacionException("Genero invalido!!");
        }
        this.genero = genero;
    }

    public void setEntrega(String entrega) {
        if(this.getEstadoOrden().equals("FINALIZADA")) throw new IllegalStateException("Orden ya esta finalizada!!");
        if(entrega == null ||
                !entrega.equals("Digital")
                        && !entrega.equals("Masterizada")){
            throw new ValidacionException("Entrega invalida!!");
        }
        this.entrega=entrega;
    }

    //METODOS

    @Override
    public double calcularValor() {
        double tarifaGenero;
        double recargoEntrega;
        if("Voz".equals(genero)){
            tarifaGenero=2000;
        }else tarifaGenero =3500;

        if("Digital".equals(entrega)){
            recargoEntrega=0;
        }else recargoEntrega =500;

        return this.getCantidadSesiones()*(tarifaGenero+recargoEntrega);
    }

    @Override
    public String obtenerResumen() {
        return "Codigo: "+this.getCodigo()+
                ", Desc: "+this.getDescripcion()+
                ", Genero: "+this.genero+
                ", Entrega: "+this.getEntrega()+
                ", Sesiones: "+this.getCantidadSesiones()+
                ", Artista: "+this.getArtista().getCodigo()+
                ", Valor $"+this.calcularValor()+
                ", Estado: "+this.getEstadoOrden();
    }




}
