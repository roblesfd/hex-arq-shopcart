package org.fernandodev.shoppingcart.adapter.out.persistence.inmemory;

import org.fernandodev.shoppingcart.adapter.out.persistence.DemoCustomers;
import org.fernandodev.shoppingcart.application.port.out.persistence.CustomerRepository;
import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@ConditionalOnProperty(name = "persistence", havingValue = "inmemory")
@Repository
public class InMemoryCustomerRepository  implements CustomerRepository {
    private final Map<CustomerId, Customer> customers = new ConcurrentHashMap<>();

    public InMemoryCustomerRepository() {
        save(DemoCustomers.CUSTOMER_1);
    }

    @Override
    public void save(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
    }

    @Override
    public Optional<Customer> findByCustomerId(CustomerId customerId) {
        return Optional.ofNullable(customers.get(customerId));
    }
}
