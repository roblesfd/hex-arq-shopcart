package org.fernandodev.shoppingcart.adapter.in.rest.cart.dto;

import org.fernandodev.shoppingcart.model.cart.CartItem;
import org.fernandodev.shoppingcart.model.cart.Quantity;
import org.fernandodev.shoppingcart.model.product.Product;

public record CartItemDto(Product product, Quantity quantity) {
  static CartItemDto fromDomainModel(CartItem item) {
    return new CartItemDto(item.product(), item.quantity());
  }
}
