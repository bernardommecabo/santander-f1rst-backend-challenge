package br.com.f1rst.employee_manager.employee.application.repository;

import br.com.f1rst.employee_manager.employee.domain.Employee;

public interface EmployeeRepository {
    Employee save(Employee employee);
}
