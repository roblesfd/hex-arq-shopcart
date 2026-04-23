package org.fernandodev.shoppingcart.model.order;

import java.time.LocalDateTime;
import java.util.Currency;
import java.util.List;
import java.util.Objects;
import lombok.Getter;
import lombok.experimental.Accessors;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.customer.Customer;

@Accessors(fluent = true)
@Getter
public class Order {
  private final OrderId id;
  private final Customer customer;
  private final List<OrderItem> items;
  private final Money totalAmount;
  private OrderStatus status;
  private final LocalDateTime createdAt;

  public Order(OrderId id, Customer customer, List<OrderItem> items, Currency currency) {

    if (items == null || items.isEmpty()) {
      throw new IllegalArgumentException("La orden no puede estar vacía");
    }

    this.id = Objects.requireNonNull(id);
    this.customer = Objects.requireNonNull(customer);
    this.items = List.copyOf(items);
    this.totalAmount = calculateTotal(currency);
    this.status = OrderStatus.CREATED;
    this.createdAt = LocalDateTime.now();
  }

  private Money calculateTotal(Currency currency) {
    return items.stream().map(OrderItem::subtotal).reduce(Money.zero(currency), Money::add);
  }

  public void markAsPaid() {
    if (status != OrderStatus.CREATED) {
      throw new IllegalStateException("Solo ordenes con estado CREATED se pueden pagar");
    }
    this.status = OrderStatus.PAID;
  }

  public void cancel() {
    if (status == OrderStatus.PAID) {
      throw new IllegalStateException("Ordenes pagadas no se pueden cancelar");
    }
    this.status = OrderStatus.CANCELLED;
  }

  public List<OrderItem> items() {
    return List.copyOf(items);
  }

  public int numberOfItems() {
    return items().stream().mapToInt(item -> item.quantity().value()).sum();
  }
}
