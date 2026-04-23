package org.fernandodev.shoppingcart.application.port.out.persistence;

import java.util.Optional;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;

public interface CartRepository {
  void save(Cart cart);

  Optional<Cart> findById(CartId cartId);

  void deleteById(CartId cartId);
}
