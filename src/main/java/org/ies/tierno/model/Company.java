package org.ies.tierno.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.log4j.Log4j;
import org.ies.tierno.exceptions.DepartmentNotFoundException;
import org.ies.tierno.exceptions.EmployeeNoFoundException;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@Log4j
public class Company {
    private String name;
    private Map<String, Department> departmentsByName;

    public void showDepartments(){
        departmentsByName.values().forEach(Department::showInfo);
    }

    public Department getDepartment(String departmentName) throws DepartmentNotFoundException {
       return departmentsByName.values().stream()
                .filter(department -> department.isTheDepartment(departmentName))
                .findFirst()
                .orElseThrow(() -> new DepartmentNotFoundException(name));
    }

    public List<Employee> getDepartmentEmloyees(String departmentName) throws DepartmentNotFoundException{
        return getDepartment(departmentName).getEmployees();
    }

    public Employee getEmployeeByNif(String nif) throws EmployeeNoFoundException {
        return departmentsByName.values().stream()
                .flatMap(department -> department.getEmployees().stream())
                .filter(employee -> employee.getNif().equals(nif))
                .findFirst()
                .orElseThrow(() -> new EmployeeNoFoundException(nif));
    }
}
