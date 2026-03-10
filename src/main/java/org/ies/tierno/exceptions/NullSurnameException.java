package org.ies.tierno.exceptions;

public class NullSurnameException extends Exception{
    private final String surname;

    public NullSurnameException(String surname) {
        super("El APELLIDO no puede estar vacío.");
        this.surname = surname;
    }
}
