package org.fernandodev.shoppingcart.application.port.in.cart;

import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;

public interface GetCartUseCase {
  Cart getCart(CartId cartId) throws CartNotFoundException;
}
