package br.com.f1rst.employee_manager.employee.application.service;

import br.com.f1rst.employee_manager.employee.api.DTOs.request.EmployeeRequest;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeDetailedResponse;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeResponse;
import br.com.f1rst.employee_manager.employee.application.repository.EmployeeRepository;
import br.com.f1rst.employee_manager.employee.domain.Employee;
import br.com.f1rst.employee_manager.handlers.exceptions.APIException;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Log4j2
public class EmployeeApplicationService implements EmployeeService {

  private final EmployeeRepository employeeRepository;

  @Override
  public EmployeeResponse registerEmployee(EmployeeRequest request) {
    log.info("[start] EmployeeApplicationService - registerEmployee");
    Employee registeredEmployee = employeeRepository.save(new Employee(request));
    log.info("[finish] EmployeeApplicationService - registerEmployee");
    return new EmployeeResponse(registeredEmployee);
  }

  @Override
  public List<EmployeeResponse> findAllEmployees() {
    log.info("[start] EmployeeApplicationService - findAllEmployees");
    List<Employee> employeeList = employeeRepository.findAll();
    log.info("[finish] EmployeeApplicationService - findAllEmployees");
    return employeeList.stream().map(EmployeeResponse::new).toList();
  }

  @Override
  public EmployeeDetailedResponse findEmployeeDetails(UUID employeeId) {
    log.info("[start] EmployeeApplicationService - findEmployeeDetails");
    Employee employee =
        employeeRepository
            .findById(employeeId)
            .orElseThrow(() -> APIException.build(HttpStatus.NOT_FOUND, "Employee not found"));
    ;
    log.info("[finish] EmployeeApplicationService - findEmployeeDetails");
    return new EmployeeDetailedResponse(employee);
  }

  @Override
  public EmployeeDetailedResponse updateEmployee(UUID employeeId, EmployeeRequest request) {
    log.info("[start] EmployeeApplicationService - updateEmployee");

    Employee employee =
        employeeRepository
            .findById(employeeId)
            .orElseThrow(() -> APIException.build(HttpStatus.NOT_FOUND, "Employee not found"));
    employee.updateEmployee(request);
    employeeRepository.save(employee);
    log.info("[finish] EmployeeApplicationService - updateEmployee");
    return new EmployeeDetailedResponse(employee);
  }

  @Override
  public void deleteEmployee(UUID employeeId) {
    log.info("[start] EmployeeApplicationService - deleteEmployee");
    Employee employee =
        employeeRepository
            .findById(employeeId)
            .orElseThrow(() -> APIException.build(HttpStatus.NOT_FOUND, "Employee not found"));
    employeeRepository.delete(employee);
    log.info("[finish] EmployeeApplicationService - deleteEmployee");
  }
}
