package org.ies.tierno.exceptions;

public class NullWorkstationException extends Exception{
    private final String workstation;

    public NullWorkstationException(String workstation) {
        super("El PUESTO DE TRABAJO no puede estar vacío.");
        this.workstation = workstation;
    }
}
