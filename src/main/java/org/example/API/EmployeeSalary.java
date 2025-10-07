package org.example.API;

public record EmployeeSalary(int id, String name, String department, double salary) {
    public EmployeeSalary {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
    }
}
