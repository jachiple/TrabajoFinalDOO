package cl.duoc.audionorte.excepciones;

public class ValidacionException extends IllegalArgumentException {
    public ValidacionException(String message) {
        super(message);
    }

    //Para validadores de reglas de negocio
}
