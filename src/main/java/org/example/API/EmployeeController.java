package org.example.API;

import org.example.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/employee")
public class EmployeeController {

    @Autowired
    EmployeeService service;

    @PostMapping(value = "/insert")
    ResponseEntity<?> insertEmployee(@RequestBody Employee emp){
        Employee employee=service.insertEmployee(emp);
        return new ResponseEntity<>(employee,HttpStatus.OK);
    }

    @GetMapping(value = "/fetchData")
    ResponseEntity<?> getEmployee(@RequestParam(value = "code") String code){
        Employee employee=service.getEmployee(code);
        return new ResponseEntity<>(employee,HttpStatus.OK);
    }

    @PutMapping(value = "/update/{id}")
    ResponseEntity<?> updateEmployee(@RequestBody Employee emp){
        Employee employee=service.updateEmployee(emp);
        return new ResponseEntity<>(employee,HttpStatus.OK);
    }

    @DeleteMapping(value = "/delete/{id}")
    ResponseEntity<?> deleteEmployee(@PathVariable(value = "id") String id){
        String employee=service.deleteEmployee(id);
        return new ResponseEntity<>(employee,HttpStatus.OK);
    }
}
