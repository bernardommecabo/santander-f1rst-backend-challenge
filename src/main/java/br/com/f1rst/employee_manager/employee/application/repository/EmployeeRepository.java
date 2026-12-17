package br.com.f1rst.employee_manager.employee.application.repository;

import br.com.f1rst.employee_manager.employee.domain.Employee;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EmployeeRepository {
  Employee save(Employee employee);

  List<Employee> findAll();

  Optional<Employee> findById(UUID employeeId);

  void delete(Employee employee);
}
