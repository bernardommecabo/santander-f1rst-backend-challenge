package br.com.f1rst.employee_manager.employee.application.service;

import br.com.f1rst.employee_manager.employee.api.DTOs.request.EmployeeRequest;
import br.com.f1rst.employee_manager.employee.api.DTOs.response.EmployeeResponse;
import br.com.f1rst.employee_manager.employee.application.repository.EmployeeRepository;
import br.com.f1rst.employee_manager.employee.domain.Employee;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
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
}
