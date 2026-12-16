package br.com.f1rst.employee_manager.employee.domain;

import br.com.f1rst.employee_manager.employee.api.DTOs.request.EmployeeRequest;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, name = "full_name")
    private String fullName;

    @Column(nullable = false, name = "employee_role")
    private String employeeRole;

    @Column(nullable = false)
    private BigDecimal salary;

    @Column(nullable = false, name = "mobile_number")
    private String mobileNumber;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id", referencedColumnName = "id")
    private Address address;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "last_updated_at")
    private LocalDateTime lastUpdatedAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.lastUpdatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.lastUpdatedAt = LocalDateTime.now();
    }

    public Employee(EmployeeRequest request) {
        this.fullName = request.fullName();
        this.employeeRole = request.employeeRole();
        this.salary = request.salary();
        this.mobileNumber = request.mobileNumber();
        this.address = new Address(request.address());
    }

    public void updateEmployee(EmployeeRequest employeeRequest) {
        this.fullName = employeeRequest.fullName();
        this.employeeRole = employeeRequest.employeeRole();
        this.salary = employeeRequest.salary();
        this.mobileNumber = employeeRequest.mobileNumber();
        this.address = new Address(employeeRequest.address());
    }
}
