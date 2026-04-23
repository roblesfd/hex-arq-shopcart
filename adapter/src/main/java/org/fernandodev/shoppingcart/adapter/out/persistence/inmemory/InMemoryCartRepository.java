package org.fernandodev.shoppingcart.adapter.out.persistence.inmemory;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.fernandodev.shoppingcart.adapter.out.persistence.DemoCarts;
import org.fernandodev.shoppingcart.application.port.out.persistence.CartRepository;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.fernandodev.shoppingcart.model.cart.NotEnoughItemsInStockException;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

@ConditionalOnProperty(name = "persistence", havingValue = "inmemory")
@Repository
public class InMemoryCartRepository implements CartRepository {
  private final Map<CartId, Cart> carts = new ConcurrentHashMap<>();

  public InMemoryCartRepository() throws NotEnoughItemsInStockException {
    createCartsDemo();
    createCartsDemo();
    createCartsDemo();
  }

  public void createCartsDemo() throws NotEnoughItemsInStockException {
    Cart cart = DemoCarts.createCart();
    this.save(cart);
  }

  @Override
  public void save(Cart cart) {
    carts.put(cart.id(), cart);
  }

  @Override
  public Optional<Cart> findById(CartId cartId) {
    return Optional.ofNullable(carts.get(cartId));
  }

  @Override
  public void deleteById(CartId cartId) {
    carts.remove(cartId);
  }
}
