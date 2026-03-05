package org.fernandodev.shoppingcart.application.service.order;

import org.fernandodev.shoppingcart.application.port.in.customer.CustomerNotFoundException;
import org.fernandodev.shoppingcart.application.port.in.order.CreateOrderUseCase;
import org.fernandodev.shoppingcart.application.port.out.persistence.CustomerRepository;
import org.fernandodev.shoppingcart.application.port.out.persistence.OrderRepository;
import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.fernandodev.shoppingcart.model.order.OrderItem;

import java.util.Currency;
import java.util.List;
import java.util.UUID;

public class CreateOrderService implements CreateOrderUseCase {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    public CreateOrderService(OrderRepository orderRepository, CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public Order createOrder(CustomerId customerId, List<OrderItem> items, Currency currency) throws CustomerNotFoundException {
        // Solo verifica si existe el cliente
        Customer customer = customerRepository
                .findByCustomerId(customerId)
                .orElseThrow(CustomerNotFoundException::new);

        Order order = new Order(
                new OrderId(UUID.randomUUID()),
                customerId,
                items,
                currency
        );

        orderRepository.save(order);

        return order;
    }
}
