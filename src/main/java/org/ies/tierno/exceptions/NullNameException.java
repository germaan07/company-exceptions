package org.ies.tierno.exceptions;

public class NullNameException extends Exception{
    private final String name;

    public NullNameException(String name) {
        super("El NOMBRE no puede estar vacío.");
        this.name = name;
    }
}
