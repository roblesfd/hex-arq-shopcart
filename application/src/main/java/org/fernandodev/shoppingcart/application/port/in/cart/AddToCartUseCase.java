package org.fernandodev.shoppingcart.application.port.in.cart;

import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.fernandodev.shoppingcart.model.cart.NotEnoughItemsInStockException;
import org.fernandodev.shoppingcart.model.product.ProductId;

public interface AddToCartUseCase {
  Cart addToCart(CartId cartId, ProductId productId, int quantity)
      throws ProductNotFoundException, NotEnoughItemsInStockException;
}
