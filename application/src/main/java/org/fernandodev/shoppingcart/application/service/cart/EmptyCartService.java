package org.fernandodev.shoppingcart.application.service.cart;

import org.fernandodev.shoppingcart.application.port.in.cart.EmptyCartUseCase;
import org.fernandodev.shoppingcart.application.port.out.persistence.CartRepository;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

public class EmptyCartService implements EmptyCartUseCase {
    private final CartRepository cartRepository;

    public EmptyCartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    public void emptyCart(CustomerId customerId) {
        cartRepository.deleteByCustomerId(customerId);
    }
}
