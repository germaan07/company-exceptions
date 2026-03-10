package org.ies.tierno.readers.scannerReaders;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.log4j.Log4j;
import org.ies.tierno.model.Department;
import org.ies.tierno.model.Employee;
import org.ies.tierno.readers.Reader;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Data
@AllArgsConstructor
@Log4j
public class DepartmentReader implements Reader<Department> {
    private final Scanner scanner;
    private final EmployeeReader employeeReader;

    @Override
    public Department read(){
        var cont = true;
        String name = null;
        List<Employee> employees = new ArrayList<>();
        do {
            log.info("Introduce el NOMBRE del departamento: ");
            name = scanner.nextLine();

            if (name == null){
                log.error("El nombre no puede estar vacío.");
            } else {
                do {
                    employees.add(employeeReader.read());
                    var correctOption = false;
                    do {
                        log.info("¿Desea introducir más empleados (s/N)?: ");
                        var moreEmployees = scanner.nextLine();

                        if (moreEmployees.equalsIgnoreCase("S") || moreEmployees.equalsIgnoreCase("SI")){
                            correctOption = true;

                        } else if (moreEmployees.equalsIgnoreCase("N") || moreEmployees.equalsIgnoreCase("no")){
                            cont = false;
                            correctOption = true;
                        } else{
                            log.error("Opción Inválida.");
                        }
                    } while (!correctOption);
                } while (cont);
            }
        } while (cont);
        return new Department(name, employees);
    }
}
