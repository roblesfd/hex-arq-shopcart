package org.fernandodev.shoppingcart.application.port.in.cart;


import org.fernandodev.shoppingcart.model.customer.CustomerId;

public interface EmptyCartUseCase {
    void emptyCart(CustomerId customerId);
}
