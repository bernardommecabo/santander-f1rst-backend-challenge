package br.com.f1rst.employee_manager.employee.api.DTOs.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AddressRequest(
        @NotBlank(message = "Street name must not be blank")
        String streetName,

        @NotBlank(message = "Neighborhood must not be blank")
        String neighborhood,

        @NotNull(message = "House number must not be blank")
        Integer number,

        @NotBlank(message = "City must not be blank")
        String city,

        @NotBlank(message = "State must not be blank")
        String state,

        @NotBlank(message = "Country must not be blank")
        String country,

        @NotBlank(message = "Postal Code must not be blank")
        String postalCode
) {
}
