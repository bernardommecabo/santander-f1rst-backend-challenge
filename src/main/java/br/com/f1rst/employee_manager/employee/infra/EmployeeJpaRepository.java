package br.com.f1rst.employee_manager.employee.infra;

import br.com.f1rst.employee_manager.employee.domain.Employee;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeJpaRepository extends JpaRepository<Employee, UUID> {}
