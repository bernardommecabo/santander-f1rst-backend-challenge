package br.com.f1rst.employee_manager.employee.infra;

import br.com.f1rst.employee_manager.employee.application.repository.EmployeeRepository;
import br.com.f1rst.employee_manager.employee.domain.Employee;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
@Log4j2
public class EmployeeInfraRepository implements EmployeeRepository {

    private final EmployeeJpaRepository employeeJpaRepository;

    @Override
    public Employee save(Employee employee) {
        log.info("[start] EmployeeInfraRepository - save");
        Employee registeredEmployee = employeeJpaRepository.save(employee);
        log.info("[finish] EmployeeInfraRepository - save");
        return registeredEmployee;
    }
}
