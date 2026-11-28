package cl.duoc.audionorte.modelo;

public class Artista {
    private String codigo;
    private String nombre;
    private String correo;


    public Artista(String codigo, String nombre, String correo) {
        if(!validarCodigo(codigo)) throw new IllegalArgumentException("Codigo formato invalido!!");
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
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Ingrese nombre!!");
        this.nombre=nombre;
    }

    public void setCorreo(String correo) {
        if(!validarCorreo(correo)) throw new IllegalArgumentException("Correo invalido en formato!!");
        this.correo=correo;
    }


    //Esto valida el formato del correo!!
    // el matches ya retorna un true si se cumple la condicion
    // el elevado : inicio de la experion, el $ termino de la expresion!!
    private boolean validarCorreo(String correo){
        return correo != null && correo.matches("^[^\\\\s@]+@[^\\\\s@]+\\\\.[^\\\\s@]+$");
    }

    //[0-9] Valida que ocupe numeros del 0 al 9
    //{4} valida que sean 4 numeros
    private boolean validarCodigo(String codigo){
        return codigo != null && codigo.matches("ENT-[0-9]{4}");
    }
}
