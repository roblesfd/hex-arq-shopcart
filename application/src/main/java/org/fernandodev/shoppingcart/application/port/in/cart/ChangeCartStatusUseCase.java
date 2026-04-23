package org.fernandodev.shoppingcart.application.port.in.cart;

import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.fernandodev.shoppingcart.model.cart.CartStatus;

/*
Diferentes cursos de accion:
    OPEN,
    CHECKED_OUT,
    CANCELLED
*/

public interface ChangeCartStatusUseCase {
  Cart changeCartStatus(CartId cartId, CartStatus status) throws CartNotFoundException;
}
