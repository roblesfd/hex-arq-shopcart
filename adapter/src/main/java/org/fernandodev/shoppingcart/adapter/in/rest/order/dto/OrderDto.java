package org.fernandodev.shoppingcart.adapter.in.rest.order.dto;

import java.util.Currency;
import java.util.List;
import java.util.UUID;
import org.fernandodev.shoppingcart.adapter.in.rest.customer.dto.CustomerDto;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.fernandodev.shoppingcart.model.order.OrderStatus;

public record OrderDto(OrderId id, CustomerId customerId, List<OrderItemDto> items, Money total, OrderStatus status) {

  public static OrderDto fromDomainModel(Order order) {
    return new OrderDto(
        order.id(),
        order.customer().getCustomerId(),
        order.items().stream().map(OrderItemDto::fromDomainModel).toList(),
        order.totalAmount(),
        order.status()
    );
  }

  public static Order fromNewOrderRequest(OrderRequest request) {
    return new Order(
        OrderId.random(),
        CustomerDto.fromRequest(new CustomerId(UUID.fromString(request.customerId()))),
        request.items().stream().map(OrderItemDto::fromRequest).toList(),
        Currency.getInstance(request.currency()));
  }
}
