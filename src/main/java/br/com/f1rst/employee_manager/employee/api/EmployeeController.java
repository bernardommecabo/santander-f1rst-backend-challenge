package br.com.f1rst.employee_manager.employee.api;

import br.com.f1rst.employee_manager.employee.api.DTOs.request.EmployeeRequest;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeDetailedResponse;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeResponse;
import br.com.f1rst.employee_manager.employee.application.service.EmployeeService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Log4j2
@Transactional(readOnly = true)
public class EmployeeController implements EmployeeAPI {

  private final EmployeeService employeeService;

  @Override
  @Transactional
  public EmployeeResponse registerEmployee(EmployeeRequest request) {
    log.info("[start] EmployeeController - registerEmployee");
    EmployeeResponse response = employeeService.registerEmployee(request);
    log.info("[finish] EmployeeController - registerEmployee");
    return response;
  }

  @Override
  public List<EmployeeResponse> findAll() {
    log.info("[start] EmployeeController - findAllEmployees");
    List<EmployeeResponse> responses = employeeService.findAllEmployees();
    log.info("[finish] EmployeeController - findAllEmployees");
    return responses;
  }

  @Override
  public EmployeeDetailedResponse findEmployee(UUID employeeId) {
    log.info("[start] EmployeeController - findEmployeeDetails");
    EmployeeDetailedResponse detailedResponse = employeeService.findEmployeeDetails(employeeId);
    log.info("[finish] EmployeeController - findEmployeeDetails");
    return detailedResponse;
  }

  @Override
  @Transactional
  public EmployeeDetailedResponse updateEmployee(UUID employeeId, EmployeeRequest request) {
    log.info("[start] EmployeeController - updateEmployee");
    EmployeeDetailedResponse detailedResponse = employeeService.updateEmployee(employeeId, request);
    log.info("[finish] EmployeeController - updateEmployee");
    return detailedResponse;
  }

  @Override
  @Transactional
  public void deleteEmployee(UUID employeeId) {
    log.info("[start] EmployeeController - deleteEmployee");
    employeeService.deleteEmployee(employeeId);
    log.info("[finish] EmployeeController - deleteEmployee");
  }
}
