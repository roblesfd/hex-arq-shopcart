package org.fernandodev.shoppingcart.model.cart;

import java.util.*;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.product.Product;
import org.fernandodev.shoppingcart.model.product.ProductId;

@Accessors(fluent = true)
public class Cart {
  @Getter private final CartId id;
  private final Map<UUID, CartItem> items = new LinkedHashMap<>();
  @Getter @Setter private CartStatus status;

  public Cart(CartId id) {
    this.id = Objects.requireNonNull(id);
    this.status = CartStatus.OPEN;
  }

  // Operaciones de dominio
  public void addItem(Product product, Quantity quantity, UUID cartItemId)
      throws NotEnoughItemsInStockException {
    ensureOpen();
    items
        .computeIfAbsent(cartItemId, p -> new CartItem(cartItemId, product))
        .increaseQuantityBy(quantity, product.getAvailableStock());
  }

  public boolean removeItem(ProductId productId) {
    ensureOpen();
    return items.values().removeIf(i -> i.product().getId().equals(productId));
  }

  public void putProductIgnoringNotEnoughItemsInStock(
      Product product, int quantity, UUID cartItemId) {
    items.put(cartItemId, new CartItem(UUID.randomUUID(), product, new Quantity(quantity)));
  }

  public Money total() {
    return items.values().stream().map(CartItem::subtotal).reduce(Money::add).orElse(null);
  }

  public void checkout() {
    ensureOpen();
    if (items.isEmpty()) {
      throw new IllegalStateException("No se puede pagar un carrito vacío");
    }
    this.status = CartStatus.CHECKED_OUT;
  }

  public void cancel() {
    ensureOpen();
    if (this.status != CartStatus.CHECKED_OUT) {
      throw new IllegalStateException("No se puede cancelar un carrito que no este abierto/pagado");
    }
    this.status = CartStatus.CANCELLED;
  }

  private void ensureOpen() {
    if (status != CartStatus.OPEN) {
      throw new IllegalStateException("El carrito esta cerrado");
    }
  }

  private CartItem findItem(ProductId id) {
    return items.values().stream()
        .filter(i -> i.product().getId().equals(id))
        .findFirst()
        .orElse(null);
  }

  public CartItem getExistingItem(ProductId id) {
    CartItem item = findItem(id);
    if (item == null) {
      throw new IllegalArgumentException("No se encuentra el producto en el carrito");
    }
    return item;
  }

  public List<CartItem> items() {
    return List.copyOf(items.values());
  }

  public int numberOfItems() {
    return items.values().stream().mapToInt(item -> item.quantity().value()).sum();
  }
}
