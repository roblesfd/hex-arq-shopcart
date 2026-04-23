package org.fernandodev.shoppingcart.application.port.in.cart;

import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.fernandodev.shoppingcart.model.product.ProductId;

public interface RemoveItemCartUseCase {
  Cart removeItem(CartId cartId, ProductId productId) throws ProductNotFoundException;
}
