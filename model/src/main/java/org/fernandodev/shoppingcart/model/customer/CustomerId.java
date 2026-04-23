package org.fernandodev.shoppingcart.model.customer;

import java.util.Objects;
import java.util.UUID;

public record CustomerId(UUID value) {

  public CustomerId {
    Objects.requireNonNull(value, "'value' no puede ser null");
  }

  public static CustomerId random() {
    return new CustomerId(UUID.randomUUID());
  }
}
