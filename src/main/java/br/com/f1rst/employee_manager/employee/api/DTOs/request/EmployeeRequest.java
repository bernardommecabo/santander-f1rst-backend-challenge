package br.com.f1rst.employee_manager.employee.api.DTOs.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public record EmployeeRequest(
    @NotBlank(message = "Employee name must not be blank") String fullName,
    @NotBlank(message = "Employee role must not be blank") String employeeRole,
    @NotNull(message = "Employee salary must not be blank")
        @PositiveOrZero(message = "Employee salary must be positive")
        BigDecimal salary,
    @NotBlank(message = "Employee mobile phone number must not be blank") String mobileNumber,
    @NotNull(message = "Employee address must not be blank") @Valid AddressRequest address) {}
