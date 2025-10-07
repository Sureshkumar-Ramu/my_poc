package org.example.API;

import org.example.Employee;
import org.example.Exception.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepository repository;


    @Override
    public Employee insertEmployee(Employee emp) {
        return repository.save(emp);
    }

    @Override
    public Employee updateEmployee(Employee emp) {
        return repository.save(emp);
    }

    @Override
    public Employee getEmployee(String code) {
        Optional<Employee> employee=repository.findByCode(code);
        if(employee.isEmpty()){
            throw new EntityNotFoundException(code,"Employee");
        }
        return employee.get();
    }

    @Override
    public String deleteEmployee(String id) {
        Optional<Employee> employee=repository.findById(id);
        if(employee.isEmpty()){
            throw new EntityNotFoundException(id,"Employee");
        }
        repository.deleteById(id);
        return "SUCCESS";
    }
}
