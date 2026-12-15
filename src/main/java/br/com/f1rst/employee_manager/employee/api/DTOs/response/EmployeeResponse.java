package br.com.f1rst.employee_manager.employee.api.DTOs.response;

import br.com.f1rst.employee_manager.employee.domain.Employee;

import java.util.UUID;

public record EmployeeResponse(
        UUID id,
        String fullName,
        String employeeRole
) {
    public EmployeeResponse(Employee registeredEmployee) {
        this(registeredEmployee.getId(),registeredEmployee.getFullName(),registeredEmployee.getEmployeeRole());
    }
}
