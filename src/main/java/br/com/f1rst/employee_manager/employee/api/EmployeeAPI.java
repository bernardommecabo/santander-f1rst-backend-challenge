package br.com.f1rst.employee_manager.employee.api;

import br.com.f1rst.employee_manager.employee.api.DTOs.request.EmployeeRequest;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public interface EmployeeAPI {

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    EmployeeResponse registerEmployee(@RequestBody @Valid EmployeeRequest request);
}
