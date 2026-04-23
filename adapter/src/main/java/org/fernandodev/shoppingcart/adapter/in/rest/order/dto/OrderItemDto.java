package org.fernandodev.shoppingcart.adapter.in.rest.order.dto;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;
import org.fernandodev.shoppingcart.adapter.in.rest.common.ProductIdParser;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.cart.Quantity;
import org.fernandodev.shoppingcart.model.order.OrderItem;

public record OrderItemDto(
    String productId, String productName, Money unitPrice, Quantity quantity) {

  public static OrderItemDto fromDomainModel(OrderItem item) {
    return new OrderItemDto(
        String.valueOf(item.productId().value()), item.productName(), item.unitPrice(), item.quantity());
  }

  public static OrderItem fromRequest(OrderItemRequest request) {
    return new OrderItem(
        UUID.fromString(request.id()),
        ProductIdParser.parseProductId(request.productId()),
        request.productName(),
        Money.of(BigDecimal.valueOf(request.amount()), Currency.getInstance(request.currency())),
        new Quantity(request.quantity()));
  }
}
