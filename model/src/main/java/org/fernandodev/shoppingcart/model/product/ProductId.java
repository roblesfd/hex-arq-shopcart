package org.fernandodev.shoppingcart.model.product;

import java.util.Objects;
import java.util.UUID;

public record ProductId(UUID value) {
    public ProductId {
        Objects.requireNonNull(value, "ProductId no puede ser null");
    }
}
