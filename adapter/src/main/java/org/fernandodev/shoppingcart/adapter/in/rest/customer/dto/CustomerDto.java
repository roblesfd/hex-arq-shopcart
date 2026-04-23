package org.fernandodev.shoppingcart.adapter.in.rest.customer.dto;

import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

public record CustomerDto(CustomerId id) {
  public static CustomerDto fromDomainModel(Customer customer) {
    return new CustomerDto(customer.getCustomerId());
  }

  public static Customer fromRequest(CustomerId id) {
    return new Customer(id);
  }
}
