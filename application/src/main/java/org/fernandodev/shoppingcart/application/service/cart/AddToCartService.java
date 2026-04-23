package org.fernandodev.shoppingcart.application.service.cart;

import java.util.Objects;
import java.util.UUID;
import org.fernandodev.shoppingcart.application.port.in.cart.AddToCartUseCase;
import org.fernandodev.shoppingcart.application.port.in.cart.ProductNotFoundException;
import org.fernandodev.shoppingcart.application.port.out.persistence.CartRepository;
import org.fernandodev.shoppingcart.application.port.out.persistence.ProductRepository;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.fernandodev.shoppingcart.model.cart.NotEnoughItemsInStockException;
import org.fernandodev.shoppingcart.model.cart.Quantity;
import org.fernandodev.shoppingcart.model.product.Product;
import org.fernandodev.shoppingcart.model.product.ProductId;

public class AddToCartService implements AddToCartUseCase {

  private final CartRepository cartRepository;
  private final ProductRepository productRepository;

  public AddToCartService(CartRepository cartRepo, ProductRepository productRepo) {
    this.cartRepository = cartRepo;
    this.productRepository = productRepo;
  }

  @Override
  public Cart addToCart(CartId cartId, ProductId productId, int quantity)
      throws ProductNotFoundException, NotEnoughItemsInStockException {
    Objects.requireNonNull(cartId, "'cartId' no puede ser null");
    Objects.requireNonNull(productId, "'productId' no puede ser null");

    if (quantity < 1) {
      throw new IllegalArgumentException("La cantidad debe ser al menos 1");
    }

    Quantity newQuantity = new Quantity(quantity);

    Product product =
        productRepository.findById(productId).orElseThrow(ProductNotFoundException::new);
    Cart cart = cartRepository.findById(cartId).orElseGet(() -> new Cart(cartId));

    cart.addItem(product, newQuantity, UUID.randomUUID());
    cartRepository.save(cart);

    return cart;
  }
}
