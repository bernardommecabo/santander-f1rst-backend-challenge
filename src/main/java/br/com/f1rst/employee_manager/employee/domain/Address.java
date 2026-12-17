package br.com.f1rst.employee_manager.employee.domain;

import br.com.f1rst.employee_manager.employee.api.DTOs.request.AddressRequest;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Address {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  private String streetName;
  private String neighborhood;
  private Integer number;
  private String city;
  private String state;
  private String country;
  private String postalCode;

  public Address(AddressRequest address) {
    this.streetName = address.streetName();
    this.neighborhood = address.neighborhood();
    this.number = address.number();
    this.city = address.city();
    this.state = address.state();
    this.country = address.country();
    this.postalCode = address.postalCode();
  }

  public void updateAddress(AddressRequest address) {
    this.streetName = address.streetName();
    this.neighborhood = address.neighborhood();
    this.number = address.number();
    this.city = address.city();
    this.state = address.state();
    this.country = address.country();
    this.postalCode = address.postalCode();
  }
}
