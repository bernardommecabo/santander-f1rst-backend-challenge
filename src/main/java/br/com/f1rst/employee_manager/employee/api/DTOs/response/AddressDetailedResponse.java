package br.com.f1rst.employee_manager.employee.api.DTOs.response;

import br.com.f1rst.employee_manager.employee.domain.Address;

public record AddressDetailedResponse(
    String streetName,
    String neighborhood,
    Integer number,
    String city,
    String state,
    String country,
    String postalCode) {
  public AddressDetailedResponse(Address address) {
    this(
        address.getStreetName(),
        address.getNeighborhood(),
        address.getNumber(),
        address.getCity(),
        address.getState(),
        address.getCountry(),
        address.getPostalCode());
  }
}
