package org.fernandodev.shoppingcart.product;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Currency;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.product.Product;
import org.fernandodev.shoppingcart.model.product.ProductId;
import org.fernandodev.shoppingcart.model.product.ProductStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProductTest {
  private Product product;
  private ProductId productId;
  private Currency currency;

  @BeforeEach
  void setUp() {
    productId = ProductId.random();
    currency = Currency.getInstance("MXN");

    product =
        new Product(
            productId,
            "Laptop",
            Money.of(new BigDecimal("15000.00"), currency),
            "Laptop gamer premium",
            10,
            ProductStatus.ACTIVE);
  }

  @Test
  void shouldCreateProductSuccessfully() {
    assertEquals(productId, product.getId());
    assertEquals("Laptop", product.getName());
    assertEquals(10, product.getAvailableStock());
    assertEquals(ProductStatus.ACTIVE, product.getStatus());
  }

  @Test
  void shouldThrowExceptionWhenNameIsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () ->
            new Product(
                productId,
                null,
                Money.of(new BigDecimal("100.00"), currency),
                "Descripcion valida",
                10,
                ProductStatus.ACTIVE));
  }

  @Test
  void shouldThrowExceptionWhenNameIsBlank() {
    assertThrows(
        IllegalArgumentException.class,
        () ->
            new Product(
                productId,
                " ",
                Money.of(new BigDecimal("100.00"), currency),
                "Descripcion valida",
                10,
                ProductStatus.ACTIVE));
  }

  @Test
  void shouldThrowExceptionWhenPriceIsZero() {
    assertThrows(
        IllegalArgumentException.class,
        () ->
            new Product(
                productId,
                "Laptop",
                Money.zero(currency),
                "Descripcion valida",
                10,
                ProductStatus.ACTIVE));
  }

  @Test
  void shouldThrowExceptionWhenDescriptionIsTooShort() {
    assertThrows(
        IllegalArgumentException.class,
        () ->
            new Product(
                productId,
                "Laptop",
                Money.of(new BigDecimal("100.00"), currency),
                "corta",
                10,
                ProductStatus.ACTIVE));
  }

  @Test
  void shouldChangePriceSuccessfully() {
    Money newPrice = Money.of(new BigDecimal("18000.00"), currency);

    product.changePrice(newPrice);

    assertEquals(newPrice, product.getPrice());
  }

  @Test
  void shouldThrowExceptionWhenChangingPriceToZero() {
    assertThrows(IllegalArgumentException.class, () -> product.changePrice(Money.zero(currency)));
  }

  @Test
  void shouldIncreaseStockSuccessfully() {
    product.increaseStock(5);

    assertEquals(15, product.getAvailableStock());
  }

  @Test
  void shouldDecreaseStockSuccessfully() {
    product.decreaseStock(4);

    assertEquals(6, product.getAvailableStock());
  }

  @Test
  void shouldThrowExceptionWhenDecreasingMoreStockThanAvailable() {
    IllegalStateException exception =
        assertThrows(IllegalStateException.class, () -> product.decreaseStock(20));

    assertEquals("Stock insuficiente", exception.getMessage());
  }

  @Test
  void shouldActivateProduct() {
    product.deactivate();
    product.activate();

    assertEquals(ProductStatus.ACTIVE, product.getStatus());
  }

  @Test
  void shouldDeactivateProduct() {
    product.deactivate();

    assertEquals(ProductStatus.INACTIVE, product.getStatus());
  }

  @Test
  void shouldReturnTrueWhenProductIsActive() {
    assertTrue(product.isActive());
  }

  @Test
  void shouldReturnFalseWhenProductIsInactive() {
    product.deactivate();

    assertFalse(product.isActive());
  }

  @Test
  void shouldReturnTrueWhenHasSufficientStock() {
    assertTrue(product.hasSufficientStock(5));
  }

  @Test
  void shouldReturnFalseWhenHasInsufficientStock() {
    assertFalse(product.hasSufficientStock(20));
  }

  @Test
  void shouldReturnFalseWhenRequestedQuantityIsZero() {
    assertFalse(product.hasSufficientStock(0));
  }

  @Test
  void shouldCompareEqualityById() {

    Product other =
        new Product(
            productId,
            "Otro nombre",
            Money.of(new BigDecimal("200.00"), currency),
            "Otra descripcion valida",
            5,
            ProductStatus.INACTIVE);

    assertEquals(product, other);
  }
}
