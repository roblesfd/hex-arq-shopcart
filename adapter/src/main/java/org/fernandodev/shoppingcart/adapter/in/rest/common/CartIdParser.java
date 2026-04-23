package org.fernandodev.shoppingcart.adapter.in.rest.common;

import static org.fernandodev.shoppingcart.adapter.in.rest.common.ControllerCommons.clientErrorException;

import java.util.UUID;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.springframework.http.HttpStatus;

public final class CartIdParser {

  private CartIdParser() {}

  public static CartId parseCartId(String value) {
    if (value == null) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "Falta el 'cartId'");
    }

    try {
      return new CartId(UUID.fromString(value));
    } catch (IllegalArgumentException e) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "Invalid 'cartId'");
    }
  }
}
