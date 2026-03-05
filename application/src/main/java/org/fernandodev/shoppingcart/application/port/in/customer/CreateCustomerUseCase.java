package org.fernandodev.shoppingcart.application.port.in.customer;

import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

public interface CreateCustomerUseCase {
    Customer createCustomer(CustomerId customerId);
}
