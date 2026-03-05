package org.fernandodev.shoppingcart.application.port.in.cart;


import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.NotEnoughItemsInStockException;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.product.ProductId;

public interface AddToCartUseCase {
    Cart addToCart(CustomerId customerId, ProductId productId, int quantity )
            throws ProductNotFoundException, NotEnoughItemsInStockException;
}
