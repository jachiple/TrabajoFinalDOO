package cl.duoc.audionorte.modelo;

import cl.duoc.audionorte.excepciones.ValidacionException;

public class Artista {
    private final String codigo;
    private String nombre;
    private String correo;


    public Artista(String codigo, String nombre, String correo) {
        if (!validarCodigo(codigo)) throw new ValidacionException("Formato de codigo [ENT-XXXX].");
        this.codigo=codigo;
        setNombre(nombre);
        setCorreo(correo);
    }


    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    // setters con validaciones
    public void setNombre(String nombre) {
        if (nombre == null
                || nombre.isBlank()) throw new ValidacionException("Ingrese nombre!!");
        this.nombre=nombre;
    }

    //Ver si se puede mejorar la validacion del (@, .com) mas adelante
    //Por que se podria poner @. y igual lo validaria correcto :/
    public void setCorreo(String correo) {
        if(correo == null ||
                correo.isBlank() ||
                !correo.contains("@")
                || !correo.contains(".")) throw new ValidacionException("Correo formato invalido!!");
        this.correo=correo;
    }



    //[0-9] Valida que ocupe numeros del 0 al 9
    //{4} valida que sean 4 numeros
    private boolean validarCodigo(String codigo) {
        if (codigo != null && codigo.matches("ENT-[0-9]{4}")){
            return true;
        }
        return false;
    }

    //Con esto definimos como se va a ver el nombre del artista en el formulario
    //Lee directamente el nombre registrado

    @Override
    public String toString() {
        return this.nombre;
    }
}
