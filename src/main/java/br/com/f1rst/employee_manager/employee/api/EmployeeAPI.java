package br.com.f1rst.employee_manager.employee.api;

import br.com.f1rst.employee_manager.employee.api.DTOs.request.EmployeeRequest;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeDetailedResponse;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeResponse;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public interface EmployeeAPI {

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  EmployeeResponse registerEmployee(@RequestBody @Valid EmployeeRequest request);

  @GetMapping
  @ResponseStatus(HttpStatus.OK)
  List<EmployeeResponse> findAll();

  @GetMapping("/{employeeId}")
  @ResponseStatus(HttpStatus.OK)
  EmployeeDetailedResponse findEmployee(@PathVariable UUID employeeId);

  @PutMapping("/{employeeId}")
  @ResponseStatus(HttpStatus.OK)
  EmployeeDetailedResponse updateEmployee(
      @PathVariable UUID employeeId, @RequestBody @Valid EmployeeRequest request);

  @DeleteMapping("/{employeeId}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  void deleteEmployee(@PathVariable UUID employeeId);
}
