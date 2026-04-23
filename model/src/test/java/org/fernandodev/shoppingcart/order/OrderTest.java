package org.fernandodev.shoppingcart.order;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;
import java.util.UUID;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.cart.Quantity;
import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.fernandodev.shoppingcart.model.order.OrderItem;
import org.fernandodev.shoppingcart.model.order.OrderStatus;
import org.fernandodev.shoppingcart.model.product.ProductId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrderTest {
  private Currency currency;
  private CustomerId customerId;
  private Customer customer;
  private OrderId orderId;
  private OrderItem item1;
  private OrderItem item2;

  @BeforeEach
  void setUp() {
    currency = Currency.getInstance("MXN");
    customerId = CustomerId.random();
    orderId = OrderId.random();
    item1 =
        new OrderItem(
            UUID.randomUUID(),
            ProductId.random(),
            "Laptop",
            Money.of(new BigDecimal("1000.00"), currency),
            new Quantity(2));
    item2 =
        new OrderItem(
            UUID.randomUUID(),
            ProductId.random(),
            "Mouse",
            Money.of(new BigDecimal("500.00"), currency),
            new Quantity(1));
    customer = new Customer(customerId);
  }

  @Test
  void shouldCreateOrderSuccessfully() {

    Order order = new Order(orderId, customer, List.of(item1), currency);

    assertEquals(OrderStatus.CREATED, order.status());
    assertEquals(orderId, order.id());
    assertEquals(customerId, order.customer().getCustomerId());
    assertNotNull(order.createdAt());
  }

  @Test
  void shouldThrowExceptionWhenCreatingEmptyOrder() {
    IllegalArgumentException exception =
        assertThrows(
            IllegalArgumentException.class,
            () -> new Order(orderId, customer, List.of(), currency));
    assertEquals("La orden no puede estar vacía", exception.getMessage());
  }

  @Test
  void shouldCalculateTotalAmountCorrectly() {
    Order order = new Order(orderId, customer, List.of(item1, item2), currency);

    assertEquals(Money.of(new BigDecimal("2500.00"), currency), order.totalAmount());
  }

  @Test
  void shouldMarkOrderAsPaid() {
    Order order = new Order(orderId, customer, List.of(item1), currency);

    order.markAsPaid();

    assertEquals(OrderStatus.PAID, order.status());
  }

  @Test
  void shouldThrowExceptionWhenMarkingAlreadyPaidOrder() {
    Order order = new Order(orderId, customer, List.of(item1), currency);

    order.markAsPaid();

    IllegalStateException exception = assertThrows(IllegalStateException.class, order::markAsPaid);

    assertEquals("Solo ordenes con estado CREATED se pueden pagar", exception.getMessage());
  }

  @Test
  void shouldCancelCreatedOrder() {
    Order order = new Order(orderId, customer, List.of(item1), currency);

    order.cancel();

    assertEquals(OrderStatus.CANCELLED, order.status());
  }

  @Test
  void shouldThrowExceptionWhenCancellingPaidOrder() {
    Order order = new Order(orderId, customer, List.of(item1), currency);

    order.markAsPaid();

    IllegalStateException exception = assertThrows(IllegalStateException.class, order::cancel);

    assertEquals("Ordenes pagadas no se pueden cancelar", exception.getMessage());
  }

  @Test
  void shouldReturnDefensiveCopyOfItems() {
    Order order = new Order(orderId, customer, List.of(item1), currency);

    List<OrderItem> items = order.items();

    assertThrows(UnsupportedOperationException.class, () -> items.add(item1));
  }

  @Test
  void shouldReturnCorrectNumberOfItems() {
    Order order = new Order(orderId, customer, List.of(item1, item2), currency);

    assertEquals(3, order.numberOfItems());
  }
}
