package br.com.f1rst.employee_manager.employee.api.DTOs.response;

import br.com.f1rst.employee_manager.employee.domain.Employee;
import java.math.BigDecimal;
import java.util.UUID;

public record EmployeeDetailedResponse(
    UUID id,
    String fullName,
    String employeeRole,
    BigDecimal salary,
    String mobileNumber,
    AddressDetailedResponse address) {
  public EmployeeDetailedResponse(Employee employee) {
    this(
        employee.getId(),
        employee.getFullName(),
        employee.getEmployeeRole(),
        employee.getSalary(),
        employee.getMobileNumber(),
        new AddressDetailedResponse(employee.getAddress()));
  }
}
