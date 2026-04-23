package org.fernandodev.shoppingcart.adapter.out.persistence.inmemory;

import org.fernandodev.shoppingcart.adapter.out.persistence.DemoCarts;
import org.fernandodev.shoppingcart.adapter.out.persistence.DemoCustomers;
import org.fernandodev.shoppingcart.adapter.out.persistence.DemoOrders;
import org.fernandodev.shoppingcart.application.port.out.persistence.OrderRepository;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@ConditionalOnProperty(name = "persistence", havingValue = "inmemory")
@Repository
public class InMemoryOrderRepository implements OrderRepository {
    private final Map<OrderId, Order> orders = new ConcurrentHashMap<>();

    public InMemoryOrderRepository(){
        Order order = createOrderDemo();
        save(order);
    }

    public Order createOrderDemo() {
      return DemoOrders.createOrderFromCart(
          DemoCarts.createCart(), DemoCustomers.DEMO_CUSTOMERS.get(0)
      );
    }

    @Override
    public void save(Order order) {
        orders.put(order.id(), order);
    }

    @Override
    public Optional<Order> findByOrderId(OrderId orderId) {
        return Optional.ofNullable(orders.get(orderId));
    }

    @Override
    public List<Order> findAllByCustomerId(CustomerId customerId) {
        return orders.values()
                .stream()
                .filter(order -> order.customer().getCustomerId().equals(customerId))
                .toList();
    }
}
