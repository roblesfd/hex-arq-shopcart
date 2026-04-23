package org.fernandodev.shoppingcart.adapter.in.rest.order;

import static org.fernandodev.shoppingcart.adapter.in.rest.common.ControllerCommons.clientErrorException;

import java.util.Currency;
import java.util.List;
import org.fernandodev.shoppingcart.adapter.in.rest.common.CustomerIdParser;
import org.fernandodev.shoppingcart.adapter.in.rest.order.dto.OrderDto;
import org.fernandodev.shoppingcart.adapter.in.rest.order.dto.OrderItemDto;
import org.fernandodev.shoppingcart.adapter.in.rest.order.dto.OrderRequest;
import org.fernandodev.shoppingcart.application.port.in.customer.CustomerNotFoundException;
import org.fernandodev.shoppingcart.application.port.in.customer.GetCustomerUseCase;
import org.fernandodev.shoppingcart.application.port.in.order.CreateOrderUseCase;
import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderItem;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class CreateOrderController {
  private final CreateOrderUseCase createOrderUseCase;
  private final GetCustomerUseCase getCustomerUseCase;

  public CreateOrderController(
      CreateOrderUseCase createOrderUseCase, GetCustomerUseCase getCustomerUseCase) {
    this.createOrderUseCase = createOrderUseCase;
    this.getCustomerUseCase = getCustomerUseCase;
  }

  @PostMapping
  public OrderDto createOrder(@RequestBody OrderRequest request) {
    CustomerId customerId = CustomerIdParser.parseCustomerId(request.customerId());
    List<OrderItem> items = request.items().stream().map(OrderItemDto::fromRequest).toList();
    Currency currency = Currency.getInstance(request.currency());
    Customer customer = getCustomerUseCase.get(customerId);

    try {
      Order order = createOrderUseCase.create(customer, items, currency);
      return OrderDto.fromDomainModel(order);
    } catch (CustomerNotFoundException e) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "No se encontró el cliente solicitado");
    }
  }
}
