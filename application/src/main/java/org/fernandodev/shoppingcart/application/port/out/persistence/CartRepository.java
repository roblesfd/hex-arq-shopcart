package org.fernandodev.shoppingcart.application.port.out.persistence;

import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

import java.util.Optional;

public interface CartRepository {
    void save(Cart cart);
    Optional<Cart> findByCustomerId(CustomerId customerId);
    void deleteByCustomerId(CustomerId customerId);
}
