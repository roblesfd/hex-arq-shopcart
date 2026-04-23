package org.fernandodev.shoppingcart.cart;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.cart.*;
import org.fernandodev.shoppingcart.model.product.Product;
import org.fernandodev.shoppingcart.model.product.ProductId;
import org.fernandodev.shoppingcart.model.product.ProductStatus;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CartTest {
  private Cart cart;
  private Product product1;
  private Product product2;
  private UUID cartItemId;

  @BeforeEach
  void setUp() {
    cart = new Cart(CartId.random());
    product1 =
        new Product(
            ProductId.random(),
            "Product 1",
            Money.of(BigDecimal.valueOf(10.0), Currency.getInstance("MXN")),
            "description",
            10,
            ProductStatus.ACTIVE);

    product2 =
        new Product(
            ProductId.random(),
            "Product 2",
            Money.of(BigDecimal.valueOf(50.0), Currency.getInstance("MXN")),
            "description",
            15,
            ProductStatus.ACTIVE);

    cartItemId = UUID.randomUUID();
  }

  @AfterEach
  void tearDown() {
    cart = null;
    product1 = null;
    product2 = null;
    cartItemId = null;
  }

  @Test
  void shouldThrowExceptionWhenAddingNullCustomerId() {
    assertThrows(NullPointerException.class, () -> new Cart(null));
  }

  @Test
  void shouldThrowExceptionWhenAddingNullProduct() {
    assertThrows(NullPointerException.class, () -> cart.addItem(null, null, null));
  }

  @Test
  void shouldThrowExceptionWhenAddingInvalidQuantity() {
    assertThrows(
        NotEnoughItemsInStockException.class,
        () -> cart.addItem(product1, new Quantity(12), UUID.randomUUID()));
  }

  @Test
  void shouldThrowExceptionWhenAddingItemToClosedCart() {
    cart.status(CartStatus.CANCELLED);
    assertThrows(
        IllegalStateException.class,
        () -> cart.addItem(product1, new Quantity(1), UUID.randomUUID()));
  }

  @Test
  void shouldHave2AddedItems() throws NotEnoughItemsInStockException {
    cart.addItem(product1, new Quantity(1), UUID.randomUUID());
    cart.addItem(product2, new Quantity(3), UUID.randomUUID());

    assertEquals(2, cart.items().size());
  }

  @Test
  void shouldIncreaseQuantityToAlreadyAddedItem() throws NotEnoughItemsInStockException {
    ProductId productId = product1.getId();
    cart.addItem(product1, new Quantity(2), cartItemId);
    cart.addItem(product1, new Quantity(3), cartItemId);

    assertEquals(5, cart.getExistingItem(productId).quantity().value());
  }

  @Test
  void shouldHaveLessItemsWhenRemoveItem() {
    cart.removeItem(product1.getId());

    assertEquals(0, cart.items().size());
  }

  @Test
  void shouldReturnFalseWhenRemovingNonExistentItem() {
    assertFalse(cart.removeItem(product2.getId()));
  }

  @Test
  void shouldCalculateTotal() throws NotEnoughItemsInStockException {
    cart.addItem(product1, new Quantity(1), UUID.randomUUID());
    cart.addItem(product2, new Quantity(3), UUID.randomUUID());

    assertEquals(Money.of(new BigDecimal("160.0"), Currency.getInstance("MXN")), cart.total());
  }

  @Test
  void shouldCheckoutSuccessfullyWhenCartHasItems() throws NotEnoughItemsInStockException {
    cart.addItem(product1, new Quantity(1), UUID.randomUUID());
    cart.checkout();
    assertEquals(CartStatus.CHECKED_OUT, cart.status());
  }

  @Test
  void shouldThrowExceptionWhenCheckoutEmptyCart() {
    IllegalStateException exception =
        assertThrows(IllegalStateException.class, () -> cart.checkout());

    assertEquals("No se puede pagar un carrito vacío", exception.getMessage());
  }

  @Test
  void shouldThrowExceptionWhenCheckoutAlreadyCheckedOutCart()
      throws NotEnoughItemsInStockException {

    cart.addItem(product1, new Quantity(1), UUID.randomUUID());
    cart.checkout();

    assertThrows(IllegalStateException.class, () -> cart.checkout());
  }

  @Test
  void shouldSubtractQuantity() {
    Quantity quantity = new Quantity(5);
    Quantity subtrahend = new Quantity(3);

    assertEquals(2, quantity.subtract(subtrahend).value());
  }
}
