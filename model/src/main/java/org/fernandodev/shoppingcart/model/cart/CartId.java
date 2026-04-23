package org.fernandodev.shoppingcart.model.cart;

import java.util.Objects;
import java.util.UUID;

public record CartId(UUID value) {

  public CartId {
    Objects.requireNonNull(value, "'value' no puede ser null");
  }

  public static CartId random() {
    return new CartId(UUID.randomUUID());
  }
}
