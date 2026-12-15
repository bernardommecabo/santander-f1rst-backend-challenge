package br.com.f1rst.employee_manager.employee.api;

import br.com.f1rst.employee_manager.employee.api.DTOs.request.EmployeeRequest;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeResponse;
import br.com.f1rst.employee_manager.employee.application.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Log4j2
public class EmployeeController implements EmployeeAPI {

    private final EmployeeService employeeService;

    @Override
    public EmployeeResponse registerEmployee(EmployeeRequest request) {
        log.info("[start] EmployeeController - registerEmployee");
        EmployeeResponse response = employeeService.registerEmployee(request);
        log.info("[finish] EmployeeController - registerEmployee");
        return response;
    }
}
