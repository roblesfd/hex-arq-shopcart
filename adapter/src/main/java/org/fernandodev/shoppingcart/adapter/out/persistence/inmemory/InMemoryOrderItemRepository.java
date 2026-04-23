package org.fernandodev.shoppingcart.adapter.out.persistence.inmemory;

import org.fernandodev.shoppingcart.application.port.out.persistence.OrderItemRepository;
import org.fernandodev.shoppingcart.model.order.OrderItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryOrderItemRepository implements OrderItemRepository {
    private final Map<UUID, List<OrderItem>> orderItems = new ConcurrentHashMap<>();

    @Override
    public void save(OrderItem item, UUID orderId) {
        orderItems.computeIfAbsent(orderId, k -> new ArrayList<>()).add(item);
    }
}
