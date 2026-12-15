package br.com.f1rst.employee_manager.employee.api;

import br.com.f1rst.employee_manager.employee.api.DTOs.request.EmployeeRequest;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeDetailedResponse;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/employee")
public interface EmployeeAPI {

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    EmployeeResponse registerEmployee(@RequestBody @Valid EmployeeRequest request);

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    List<EmployeeResponse> findAll();

    @GetMapping("/{employeeId}")
    @ResponseStatus(HttpStatus.OK)
    EmployeeDetailedResponse findEmployee(@RequestParam UUID employeeId);
}
