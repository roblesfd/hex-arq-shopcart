package org.fernandodev.shoppingcart.application.port.out.persistence;

import java.util.Optional;
import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

public interface CustomerRepository {
  void save(Customer customer);

  Optional<Customer> findByCustomerId(CustomerId customerId);
}
