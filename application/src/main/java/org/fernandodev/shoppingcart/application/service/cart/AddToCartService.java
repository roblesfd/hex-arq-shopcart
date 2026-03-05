package org.fernandodev.shoppingcart.application.service.cart;

import org.fernandodev.shoppingcart.application.port.in.cart.AddToCartUseCase;
import org.fernandodev.shoppingcart.application.port.in.cart.ProductNotFoundException;
import org.fernandodev.shoppingcart.application.port.out.persistence.CartRepository;
import org.fernandodev.shoppingcart.application.port.out.persistence.ProductRepository;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.NotEnoughItemsInStockException;
import org.fernandodev.shoppingcart.model.cart.Quantity;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.product.Product;
import org.fernandodev.shoppingcart.model.product.ProductId;

import java.util.Objects;

public class AddToCartService implements AddToCartUseCase {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public AddToCartService(
            CartRepository cartRepo, ProductRepository productRepo) {
        this.cartRepository = cartRepo;
        this.productRepository = productRepo;
    }


    @Override
    public Cart addToCart(CustomerId customerId, ProductId productId, int quantity) throws ProductNotFoundException, NotEnoughItemsInStockException {
        Objects.requireNonNull(customerId, "'customerId' no puede ser null");
        Objects.requireNonNull(productId, "'productId' no puede ser null");

        if(quantity < 1) {
            throw new IllegalArgumentException("La cantidad debe ser al menos 1");
        }

        Quantity newQuantity = new Quantity(quantity);

        Product product = productRepository
                .findById(productId)
                .orElseThrow(ProductNotFoundException::new);
        Cart cart = cartRepository.
                findByCustomerId(customerId)
                .orElseGet(() -> new Cart(customerId));

        cart.addItem(product, newQuantity);
        cartRepository.save(cart);

        return cart;
    }
}
