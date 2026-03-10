package org.ies.tierno.apps;

import org.ies.tierno.exceptions.DepartmentNotFoundException;
import org.ies.tierno.exceptions.EmployeeNoFoundException;
import org.ies.tierno.model.Company;

public interface AppCompany {
    void run(Company company) throws EmployeeNoFoundException, DepartmentNotFoundException;
}
