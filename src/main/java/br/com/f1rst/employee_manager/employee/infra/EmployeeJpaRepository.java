package br.com.f1rst.employee_manager.employee.infra;

import br.com.f1rst.employee_manager.employee.domain.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmployeeJpaRepository extends JpaRepository<Employee, UUID> {
}
