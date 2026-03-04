package org.fernandodev.shoppingcart.model.cart;

import java.util.Objects;
import java.util.UUID;

public record CartId(UUID value) {
    public CartId {
        Objects.requireNonNull(value, "CartId no puede ser null");
    }
}
