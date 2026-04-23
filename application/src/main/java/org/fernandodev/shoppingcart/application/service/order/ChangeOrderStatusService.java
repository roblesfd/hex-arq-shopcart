package org.fernandodev.shoppingcart.application.service.order;

import org.fernandodev.shoppingcart.application.port.in.order.ChangeOrderStatusUseCase;
import org.fernandodev.shoppingcart.application.port.in.order.OrderNotFoundException;
import org.fernandodev.shoppingcart.application.port.out.persistence.OrderRepository;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.fernandodev.shoppingcart.model.order.OrderStatus;

public class ChangeOrderStatusService implements ChangeOrderStatusUseCase {
  private final OrderRepository orderRepository;

  public ChangeOrderStatusService(OrderRepository orderRepository) {
    this.orderRepository = orderRepository;
  }

  @Override
  public Order changeStatus(OrderId orderId, OrderStatus status) throws OrderNotFoundException {
    Order order = orderRepository.findByOrderId(orderId).orElseThrow(OrderNotFoundException::new);

    switch (status) {
      case CANCELLED -> order.cancel();
      case PAID -> order.markAsPaid();
    }

    orderRepository.save(order);

    return order;
  }
}
