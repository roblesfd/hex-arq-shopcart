package org.fernandodev.shoppingcart.application.port.in.cart;

import org.fernandodev.shoppingcart.model.cart.CartId;

public interface EmptyCartUseCase {
  void emptyCart(CartId cartId);
}
