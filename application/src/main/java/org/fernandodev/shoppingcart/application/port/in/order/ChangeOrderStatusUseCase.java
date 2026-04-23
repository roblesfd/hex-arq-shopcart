package org.fernandodev.shoppingcart.application.port.in.order;

import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.fernandodev.shoppingcart.model.order.OrderStatus;

/*
Diferentes cursos de accion por cada estado:
    CREATED,
    PAID,
    CANCELLED
*/

public interface ChangeOrderStatusUseCase {
  Order changeStatus(OrderId orderId, OrderStatus status) throws OrderNotFoundException;
}
