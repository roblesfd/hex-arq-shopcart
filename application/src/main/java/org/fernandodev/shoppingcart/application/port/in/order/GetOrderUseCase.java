package org.fernandodev.shoppingcart.application.port.in.order;

import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;

public interface GetOrderUseCase {
  Order get(OrderId orderId) throws OrderNotFoundException;
}
