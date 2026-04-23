package org.fernandodev.shoppingcart.application.service.cart;

import org.fernandodev.shoppingcart.application.port.in.cart.ChangeCartStatusUseCase;
import org.fernandodev.shoppingcart.application.port.out.persistence.CartRepository;
import org.fernandodev.shoppingcart.application.port.out.persistence.CustomerRepository;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.fernandodev.shoppingcart.model.cart.CartStatus;

public class ChangeCartStatusService implements ChangeCartStatusUseCase {
  private final CartRepository cartRepository;
  private final CustomerRepository customerRepository;

  public ChangeCartStatusService(
      CartRepository cartRepository, CustomerRepository customerRepository) {
    this.cartRepository = cartRepository;
    this.customerRepository = customerRepository;
  }

  @Override
  public Cart changeCartStatus(CartId cartId, CartStatus status) {
    Cart cart = cartRepository.findById(cartId).orElseGet(() -> new Cart(cartId));

    switch (status) {
      case CHECKED_OUT -> cart.checkout();
      case CANCELLED -> cart.cancel();
      default -> {}
    }

    cartRepository.save(cart);

    return cart;
  }
}
