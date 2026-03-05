package org.fernandodev.shoppingcart.application.service.order;

import org.fernandodev.shoppingcart.application.port.in.order.GetOrderUseCase;
import org.fernandodev.shoppingcart.application.port.in.order.OrderNotFoundException;
import org.fernandodev.shoppingcart.application.port.out.persistence.OrderRepository;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;

public class GetOrderService implements GetOrderUseCase {
    private final OrderRepository orderRepository;

    public GetOrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }


    @Override
    public Order getOrder(OrderId orderId) throws OrderNotFoundException {
        return orderRepository
                .findByOrderId(orderId)
                .orElseThrow(OrderNotFoundException::new);
    }
}
