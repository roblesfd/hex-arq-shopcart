package org.fernandodev.shoppingcart.model.order;


import java.util.Objects;
import java.util.UUID;

public record OrderId(UUID value) {

    public OrderId {
        Objects.requireNonNull(value, "OrderId no puede ser null");
    }
}