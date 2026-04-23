package org.fernandodev.shoppingcart.application.port.out.persistence;

import org.fernandodev.shoppingcart.model.cart.CartItem;

public interface CartItemRepository {
  void save(CartItem item);
}
