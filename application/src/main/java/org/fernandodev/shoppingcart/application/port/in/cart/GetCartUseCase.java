package org.fernandodev.shoppingcart.application.port.in.cart;


import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

public interface GetCartUseCase {
    Cart getCart(CustomerId customerId);
}
