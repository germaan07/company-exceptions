package org.ies.tierno.exceptions;

public class NullNIFException extends Exception{
    private final String nif;

    public NullNIFException(String nif) {
        super("El NIF no puede estar vacío.");
        this.nif = nif;
    }
}
