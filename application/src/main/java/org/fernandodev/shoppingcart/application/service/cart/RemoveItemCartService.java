package org.fernandodev.shoppingcart.application.service.cart;

import org.fernandodev.shoppingcart.application.port.in.cart.ProductNotFoundException;
import org.fernandodev.shoppingcart.application.port.in.cart.RemoveItemCartUseCase;
import org.fernandodev.shoppingcart.application.port.out.persistence.CartRepository;
import org.fernandodev.shoppingcart.application.port.out.persistence.ProductRepository;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.product.ProductId;

public class RemoveItemCartService implements RemoveItemCartUseCase {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public RemoveItemCartService(CartRepository cartRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }


    @Override
    public Cart removeItemCart(CustomerId customerId, ProductId productId) throws ProductNotFoundException {

        // Solo verifica si existe el producto
        productRepository
                .findById(productId)
                .orElseThrow(ProductNotFoundException::new);

        Cart cart = cartRepository
                .findByCustomerId(customerId)
                .orElseGet(() -> new Cart(customerId));

        cart.removeItem(productId);

        cartRepository.save(cart);

        return cart;
    }
}
