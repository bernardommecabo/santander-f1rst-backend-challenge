package br.com.f1rst.employee_manager.employee.application.service;

import br.com.f1rst.employee_manager.employee.api.DTOs.request.EmployeeRequest;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

public interface EmployeeService {
    EmployeeResponse registerEmployee(@RequestBody @Valid EmployeeRequest request);
}
