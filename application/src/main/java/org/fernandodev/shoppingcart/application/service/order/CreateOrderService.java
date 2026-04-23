package org.fernandodev.shoppingcart.application.service.order;

import java.util.Currency;
import java.util.List;
import java.util.UUID;
import org.fernandodev.shoppingcart.application.port.in.customer.CustomerNotFoundException;
import org.fernandodev.shoppingcart.application.port.in.order.CreateOrderUseCase;
import org.fernandodev.shoppingcart.application.port.out.persistence.CustomerRepository;
import org.fernandodev.shoppingcart.application.port.out.persistence.OrderRepository;
import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.fernandodev.shoppingcart.model.order.OrderItem;

public class CreateOrderService implements CreateOrderUseCase {
  private final OrderRepository orderRepository;
  private final CustomerRepository customerRepository;

  public CreateOrderService(
      OrderRepository orderRepository, CustomerRepository customerRepository) {
    this.orderRepository = orderRepository;
    this.customerRepository = customerRepository;
  }

  @Override
  public Order create(Customer customer, List<OrderItem> items, Currency currency)
      throws CustomerNotFoundException {
    // Solo verifica si existe el cliente
    customerRepository
        .findByCustomerId(customer.getCustomerId())
        .orElseThrow(CustomerNotFoundException::new);

    Order order = new Order(new OrderId(UUID.randomUUID()), customer, items, currency);

    orderRepository.save(order);

    return order;
  }
}
