package org.fernandodev.shoppingcart.application.port.out.persistence;

import java.util.UUID;
import org.fernandodev.shoppingcart.model.order.OrderItem;

public interface OrderItemRepository {
  void save(OrderItem item, UUID orderId);
}
