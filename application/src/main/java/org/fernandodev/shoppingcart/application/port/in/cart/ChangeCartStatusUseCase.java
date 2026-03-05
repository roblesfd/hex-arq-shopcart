package org.fernandodev.shoppingcart.application.port.in.cart;

import org.fernandodev.shoppingcart.application.port.in.customer.CustomerNotFoundException;
import org.fernandodev.shoppingcart.model.cart.CartStatus;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

/*
Diferentes cursos de accion:
    OPEN,
    CHECKED_OUT,
    CANCELLED
*/

public interface ChangeCartStatusUseCase {
    void changeCartStatus(CustomerId customerId, CartStatus status) throws CustomerNotFoundException;
}
