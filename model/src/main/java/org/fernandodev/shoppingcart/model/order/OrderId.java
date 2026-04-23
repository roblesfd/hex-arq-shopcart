package org.fernandodev.shoppingcart.model.order;

import java.util.Objects;
import java.util.UUID;

public record OrderId(UUID value) {

  public OrderId {
    Objects.requireNonNull(value, "'value' no puede ser null");
  }

  public static OrderId random() {
    return new OrderId(UUID.randomUUID());
  }
}
