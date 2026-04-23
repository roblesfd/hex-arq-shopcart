package org.fernandodev.shoppingcart.application.service.cart;

import org.fernandodev.shoppingcart.application.port.in.cart.GetCartUseCase;
import org.fernandodev.shoppingcart.application.port.out.persistence.CartRepository;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;

public class GetCartService implements GetCartUseCase {
  private final CartRepository cartRepository;

  public GetCartService(CartRepository cartRepository) {
    this.cartRepository = cartRepository;
  }

  @Override
  public Cart getCart(CartId cartId) {
    return cartRepository.findById(cartId).orElseGet(() -> new Cart(cartId));
  }
}
