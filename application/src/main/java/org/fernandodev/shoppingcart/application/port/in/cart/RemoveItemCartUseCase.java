package org.fernandodev.shoppingcart.application.port.in.cart;

import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.product.ProductId;

public interface RemoveItemCartUseCase {
    Cart removeItemCart(CustomerId customerId, ProductId productId) throws ProductNotFoundException;
}
