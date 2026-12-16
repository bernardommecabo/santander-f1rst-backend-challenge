package br.com.f1rst.employee_manager.employee.infra;

import br.com.f1rst.employee_manager.employee.application.repository.EmployeeRepository;
import br.com.f1rst.employee_manager.employee.domain.Employee;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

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

    @Override
    public List<Employee> findAll() {
        log.info("[start] EmployeeInfraRepository - findAll");
        List<Employee> employeeList = employeeJpaRepository.findAll();
        log.info("[finish] EmployeeInfraRepository - findAll");
        return employeeList;
    }

    @Override
    public Employee findById(UUID employeeId) {
        log.info("[start] EmployeeInfraRepository - findById");
        Employee employee = employeeJpaRepository.findById(employeeId)
                                                    .orElseThrow(() -> new EntityNotFoundException("Employee not found"));
        log.info("[finish] EmployeeInfraRepository - findById");
        return employee;
    }

    @Override
    public void delete(Employee employee) {
        log.info("[start] EmployeeInfraRepository - delete");
        employeeJpaRepository.delete(employee);
        log.info("[finish] EmployeeInfraRepository - delete");
    }
}
