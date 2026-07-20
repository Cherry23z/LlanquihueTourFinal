package utils;

import exceptions.RutInvalidoException;

// Clase que valida el formato de un RUT.
public class ValidadorRut {

    public static void validar(String rut) throws RutInvalidoException {

        if (rut == null || rut.isBlank()) {
            throw new RutInvalidoException("El RUT no puede estar vacío.");
        }

        if (!rut.contains("-")) {
            throw new RutInvalidoException("Formato de RUT inválido.");
        }

    }

}