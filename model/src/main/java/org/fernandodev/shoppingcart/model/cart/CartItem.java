package org.fernandodev.shoppingcart.model.cart;

import java.util.Objects;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.product.Product;

@Getter
@Accessors(fluent = true)
@RequiredArgsConstructor
public class CartItem {
  private final UUID id;
  private final Product product;
  private Quantity quantity;

  public CartItem(UUID id, Product product, Quantity quantity) {
    this.id = id;
    this.product = Objects.requireNonNull(product);
    this.quantity = Objects.requireNonNull(quantity);
  }

  void increaseQuantityBy(Quantity quantity, int itemsInStock)
      throws NotEnoughItemsInStockException {

    if (this.quantity == null) { // Si no hay cantidad, es la primera vez
      checkIfEnoughStock(itemsInStock, quantity.value());
      this.quantity = quantity;
      return;
    }

    Quantity newQuantity = this.quantity().add(quantity);
    checkIfEnoughStock(itemsInStock, newQuantity.value());

    this.quantity = newQuantity;
  }

  void checkIfEnoughStock(int itemsInStock, int newQuantity) throws NotEnoughItemsInStockException {
    if (itemsInStock < newQuantity) {
      throw new NotEnoughItemsInStockException(
          "Producto %s tiene menos elementos en stock (%d) que la cantidad total solicitada (%d)"
              .formatted(product.getId(), product.getAvailableStock(), newQuantity),
          product.getAvailableStock());
    }
  }

  void changeQuantity(Quantity newQuantity) {
    this.quantity = Objects.requireNonNull(newQuantity);
  }

  Money subtotal() {
    return product.getPrice().multiply(quantity.value());
  }
}
