package org.fernandodev.shoppingcart.application.port.out.persistence;

import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

import java.util.Optional;

public interface CustomerRepository {
    void save(Customer customer);
    Optional<Customer> findByCustomerId(CustomerId customerId);
}
