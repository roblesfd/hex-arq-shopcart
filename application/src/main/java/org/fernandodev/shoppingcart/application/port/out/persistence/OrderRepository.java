package org.fernandodev.shoppingcart.application.port.out.persistence;

import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    void save(Order order);
    Optional<Order> findByOrderId(OrderId orderId);
    List<Optional<Order>> findAllByCustomerId(CustomerId customerId);
}
