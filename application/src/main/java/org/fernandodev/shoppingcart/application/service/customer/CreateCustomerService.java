package org.fernandodev.shoppingcart.application.service.customer;

import org.fernandodev.shoppingcart.application.port.in.customer.CreateCustomerUseCase;
import org.fernandodev.shoppingcart.application.port.out.persistence.CustomerRepository;
import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

public class CreateCustomerService implements CreateCustomerUseCase {
    private final CustomerRepository customerRepository;

    public CreateCustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer createCustomer(CustomerId customerId) {
        Customer customer = new Customer(customerId);
        customerRepository.save(customer);

        return customer;
    }
}
