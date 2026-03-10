package org.ies.tierno;

import org.ies.tierno.apps.CompanyExceptionsApp;
import org.ies.tierno.exceptions.DepartmentNotFoundException;
import org.ies.tierno.exceptions.EmployeeNoFoundException;
import org.ies.tierno.readers.scannerReaders.CompanyReader;
import org.ies.tierno.readers.scannerReaders.DepartmentReader;
import org.ies.tierno.readers.scannerReaders.EmployeeReader;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws EmployeeNoFoundException, DepartmentNotFoundException {
        Scanner scanner = new Scanner(System.in);
        var employeeReader = new EmployeeReader(scanner);
        var departmentReader = new DepartmentReader(scanner, employeeReader);
        var companyReader = new CompanyReader(scanner, departmentReader);
        var companyApp = new CompanyExceptionsApp(scanner);

        var company = companyReader.read();
        companyApp.run(company);

    }
}