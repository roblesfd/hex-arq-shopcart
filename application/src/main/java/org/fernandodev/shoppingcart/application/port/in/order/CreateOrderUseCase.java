package org.fernandodev.shoppingcart.application.port.in.order;

import java.util.Currency;
import java.util.List;
import org.fernandodev.shoppingcart.application.port.in.customer.CustomerNotFoundException;
import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderItem;

public interface CreateOrderUseCase {
  Order create(Customer customer, List<OrderItem> items, Currency currency)
      throws CustomerNotFoundException;
}
