package br.com.f1rst.employee_manager.employee.application.service;

import br.com.f1rst.employee_manager.employee.api.DTOs.request.EmployeeRequest;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeDetailedResponse;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.UUID;

public interface EmployeeService {
    EmployeeResponse registerEmployee(@RequestBody @Valid EmployeeRequest request);

    List<EmployeeResponse> findAllEmployees();

    EmployeeDetailedResponse findEmployeeDetails(UUID employeeId);

    EmployeeDetailedResponse updateEmployee(UUID employeeId, EmployeeRequest request);

    void deleteEmployee(UUID employeeId);
}
