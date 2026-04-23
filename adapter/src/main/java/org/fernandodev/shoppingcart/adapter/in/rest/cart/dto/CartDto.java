package org.fernandodev.shoppingcart.adapter.in.rest.cart.dto;

import java.util.List;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.cart.Cart;

public record CartDto(List<CartItemDto> lineItems, int numberOfItems, Money subTotal) {

  public static CartDto fromDomainModel(Cart cart) {
    return new CartDto(
        cart.items().stream().map(CartItemDto::fromDomainModel).toList(),
        cart.numberOfItems(),
        cart.total());
  }
}
