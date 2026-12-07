package cl.duoc.audionorte.controller;

import cl.duoc.audionorte.modelo.Artista;
import cl.duoc.audionorte.modelo.Grabacion;
import cl.duoc.audionorte.modelo.OrdenAudio;

public class OrdenFila {
    private final OrdenAudio orden;

    public OrdenFila(OrdenAudio orden) {
        this.orden = orden;
    }


    public OrdenAudio getOrden(){
        return  this.orden;
    }
    public String getCodigo(){
        return this.orden.getCodigo();
    }

    public String getTipo(){
        return this.orden instanceof Grabacion ? "Grabacion" : "Mezcla";
    }

    public String getArtista(){
        return this.orden.getArtista().getNombre();
    }

    public String getEstado(){
        return this.orden.getEstadoOrden();
    }

    public Double getValor(){
        return this.orden.calcularValor();
    }
}
