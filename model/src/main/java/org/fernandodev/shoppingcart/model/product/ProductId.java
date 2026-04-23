package org.fernandodev.shoppingcart.model.product;

import java.util.Objects;
import java.util.UUID;

public record ProductId(UUID value) {
  public ProductId {
    Objects.requireNonNull(value, "'value'no puede ser null");
  }

  public static ProductId random() {
    return new ProductId(UUID.randomUUID());
  }
}
