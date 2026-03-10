package org.ies.tierno.exceptions;

public class EmployeeNoFoundException extends Exception {
    private final String nif;

    public EmployeeNoFoundException(String nif) {
        super("El empleado con el NIF: " + nif + " no existe.");
        this.nif = nif;
    }
}
