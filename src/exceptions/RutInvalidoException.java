package exceptions;

// Excepción para validar un RUT inválido.
public class RutInvalidoException extends Exception {

    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }

}