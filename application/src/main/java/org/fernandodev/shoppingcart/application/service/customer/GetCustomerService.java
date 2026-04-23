package org.fernandodev.shoppingcart.application.service.customer;

import org.fernandodev.shoppingcart.application.port.in.customer.GetCustomerUseCase;
import org.fernandodev.shoppingcart.application.port.out.persistence.CustomerRepository;
import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

public class GetCustomerService implements GetCustomerUseCase {
  private final CustomerRepository customerRepository;

  public GetCustomerService(CustomerRepository customerRepository) {
    this.customerRepository = customerRepository;
  }

  @Override
  public Customer get(CustomerId id) {
    return customerRepository.findByCustomerId(id).get();
  }
}
