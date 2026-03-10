package org.ies.tierno.readers.scannerReaders;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.log4j.Log4j;
import org.ies.tierno.model.Company;
import org.ies.tierno.model.Department;
import org.ies.tierno.readers.Reader;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

@Data
@AllArgsConstructor
@Log4j
public class CompanyReader implements Reader<Company> {
    private final Scanner scanner;
    private final DepartmentReader departmentsReader;

    @Override
    public Company read(){
        String name = null;
        Map<String, Department> departmensByName = new HashMap<>();
        var cont = true;
        do {
            if (name == null){
                log.error("El nombre no puede estar vacío.");
            } else {
                Department department = departmentsReader.read();
                departmensByName.putIfAbsent(department.getName(), department);
                cont = addMoreDepartmets();
            }
        } while (cont);
        return new Company(name, departmensByName);
    }

    private boolean addMoreDepartmets(){
        var correctOption = false;
        do {
            log.info("¿Desea introducir más empleados (s/N)?: ");
            var moreEmployees = scanner.nextLine();

            if (moreEmployees.equalsIgnoreCase("S") || moreEmployees.equalsIgnoreCase("SI")){
                return true;

            } else if (moreEmployees.equalsIgnoreCase("N") || moreEmployees.equalsIgnoreCase("no")){
                return false;
            } else{
                log.error("Opción Inválida.");
            }
        } while (!correctOption);
        return false;
    }
}
