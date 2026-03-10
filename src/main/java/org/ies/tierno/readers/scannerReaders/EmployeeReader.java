package org.ies.tierno.readers.scannerReaders;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.log4j.Log4j;
import org.ies.tierno.exceptions.NullNIFException;
import org.ies.tierno.exceptions.NullNameException;
import org.ies.tierno.exceptions.NullSurnameException;
import org.ies.tierno.exceptions.NullWorkstationException;
import org.ies.tierno.model.Employee;
import org.ies.tierno.readers.Reader;

import java.util.Scanner;

@Data
@AllArgsConstructor
@Log4j
public class EmployeeReader implements Reader<Employee> {
    private final Scanner scanner;

    @Override
    public Employee read(){
        String workstation = null;
        String nif = null;
        String name = null;
        String surname = null;
        do {
            log.info("Introduce el NIF: ");
            nif = scanner.nextLine();
            if (nif == null) {
                log.error("El NIF no puede estar vacío");
            } else {
                log.info("Introduce el NOMBRE: ");
                name = scanner.nextLine();
                if (name == null) {
                    log.error("El NOMBRE no puede estar vacío");
                } else {
                    log.info("Introduce el APELLIDO: ");
                    surname = scanner.nextLine();
                    if (surname == null) {
                        log.error("El APELLIDO no puede estar vacío");
                    } else {
                        log.info("Introduce el PUESTO DE TRABAJO: ");
                        workstation = scanner.nextLine();
                        if (workstation == null) {
                            log.error("El PUESTO DE TRABAJO no puede estar vacío");
                        }
                    }
                }
            }
        } while (workstation == null);
        return new Employee(nif, name, surname, workstation);

    }
}
