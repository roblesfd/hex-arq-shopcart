package org.fernandodev.shoppingcart.application.service.cart;

import org.fernandodev.shoppingcart.application.port.in.cart.ChangeCartStatusUseCase;
import org.fernandodev.shoppingcart.application.port.in.customer.CustomerNotFoundException;
import org.fernandodev.shoppingcart.application.port.out.persistence.CartRepository;
import org.fernandodev.shoppingcart.application.port.out.persistence.CustomerRepository;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartStatus;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

public class ChangeCartStatusService implements ChangeCartStatusUseCase {
    private final CartRepository cartRepository;
    private final CustomerRepository customerRepository;

    public ChangeCartStatusService(CartRepository cartRepository, CustomerRepository customerRepository) {
        this.cartRepository = cartRepository;
        this.customerRepository = customerRepository;
    }


    @Override
    public void changeCartStatus(CustomerId customerId, CartStatus status) throws CustomerNotFoundException {
        // Solo verifica si customer existe
        customerRepository.findByCustomerId(customerId).orElseThrow(CustomerNotFoundException::new);
        Cart cart = cartRepository
                .findByCustomerId(customerId)
                .orElseGet(() -> new Cart(customerId));

        switch(status) {
            case CHECKED_OUT -> cart.checkout();
            case CANCELLED -> cart.cancel();
            default -> {}
        }

        cartRepository.save(cart);
    }
}
