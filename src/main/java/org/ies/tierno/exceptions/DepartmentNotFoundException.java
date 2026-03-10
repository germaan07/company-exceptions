package org.ies.tierno.exceptions;

import org.ies.tierno.model.Department;

public class DepartmentNotFoundException extends Exception {
    private final String department;

    public DepartmentNotFoundException(String department) {
        super("El departamento: " + department + " no existe.");
        this.department = department;
    }
}
