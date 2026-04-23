package org.fernandodev.shoppingcart.application.port.out.persistence;

import java.util.List;
import java.util.Optional;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;

public interface OrderRepository {
  void save(Order order);

  Optional<Order> findByOrderId(OrderId orderId);

  List<Order> findAllByCustomerId(CustomerId customerId);
}
