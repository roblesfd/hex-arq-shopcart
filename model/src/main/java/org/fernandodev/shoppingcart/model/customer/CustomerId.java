package org.fernandodev.shoppingcart.model.customer;

public record CustomerId(int value) {

    public CustomerId {
        if (value < 1) {
            throw new IllegalArgumentException("El valor debe ser un entero positivo");
        }
    }
}
