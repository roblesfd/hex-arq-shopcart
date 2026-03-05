package org.fernandodev.shoppingcart.application.port.in.order;

import org.fernandodev.shoppingcart.application.port.in.customer.CustomerNotFoundException;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderItem;
import org.fernandodev.shoppingcart.model.order.OrderStatus;

import java.util.Currency;
import java.util.List;

public interface CreateOrderUseCase {
    Order createOrder(CustomerId customerId, List<OrderItem> items, Currency currency) throws CustomerNotFoundException;
}
