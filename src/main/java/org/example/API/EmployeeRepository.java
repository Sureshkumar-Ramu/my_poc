package org.example.API;

import org.example.Employee;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends CrudRepository<Employee, String> {

    Optional<Employee> findById(@Param(value = "id")String id);

    Optional<Employee> findByCode(@Param(value = "code")String code);
}
