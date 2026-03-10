package org.ies.tierno.apps;

import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j;
import org.ies.tierno.exceptions.DepartmentNotFoundException;
import org.ies.tierno.exceptions.EmployeeNoFoundException;
import org.ies.tierno.model.Company;
import org.ies.tierno.model.Employee;

import java.util.InputMismatchException;
import java.util.Scanner;

@AllArgsConstructor
@Log4j
public class CompanyExceptionsApp implements AppCompany {
    private final Scanner scanner;
    @Override
    public void run(Company company) throws EmployeeNoFoundException, DepartmentNotFoundException {
        menu(company);
    }

    private void showMenu(){
        log.info("1. Mostrar departamentos");
        log.info("2. Ver empleados del departamento");
        log.info("3. Ver departamento");
        log.info("4. Ver empleado");
        log.info("5. Salir");
    }

    private Integer selectOption(){
        Integer option = null;
        do {
            try {
                log.info("Introduzca la opción a realizar: ");
                option = scanner.nextInt();
            } catch (InputMismatchException e){
                log.error("La opción no puede ser una letra, ha de ser un número.");
            } finally {
                scanner.nextLine();
            }
        } while (option == null);
        return option;
    }

    private void menu(Company company) throws DepartmentNotFoundException, EmployeeNoFoundException {
        Integer option = 0;
        do {
            showMenu();
            option = selectOption();

            if (option == 1){
                company.showDepartments();
            } else if (option == 2){
                optionTwo(company);
            } else if (option == 3){
                optionThree(company);
            } else if (option == 4){
                optionFour(company);
            } else {
                log.error("La opción no está en el menú.");
            }

        } while (option != 5);
    }

    private void optionTwo(Company company) throws DepartmentNotFoundException {
        do {
            log.info("Introduce el nombre del DEPARTAMENTO: ");
            String departmentName = scanner.nextLine();
            if (departmentName == null){
                log.error("El nombre no puede estar vacío.");
            } else {
                for (Employee e : company.getDepartmentEmloyees(departmentName)){
                    e.showInfo();
                }
                break;
            }
        } while (true);
    }
    private void optionThree(Company company) throws DepartmentNotFoundException {
        do {
            log.info("Introduce el nombre del DEPARTAMENTO: ");
            String departmentName = scanner.nextLine();
            if (departmentName == null){
                log.error("El nombre no puede estar vacío.");
            } else {
                company.getDepartment(departmentName).showInfo();
                break;
            }
        } while (true);
    }

    private void optionFour(Company company) throws DepartmentNotFoundException, EmployeeNoFoundException {
        do {
            log.info("Introduce el NIF del EMPLEADO: ");
            String employeeNif = scanner.nextLine();
            if (employeeNif == null){
                log.error("El NIF no puede estar vacío.");
            } else {
                company.getEmployeeByNif(employeeNif).showInfo();
                break;
            }
        } while (true);
    }
}
