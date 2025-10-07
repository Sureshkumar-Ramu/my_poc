package org.example.API;

import org.example.Employee;

public interface EmployeeService {

    Employee insertEmployee(Employee emp);

    Employee updateEmployee(Employee emp);

    Employee getEmployee(String code);

    String deleteEmployee(String id);

}
