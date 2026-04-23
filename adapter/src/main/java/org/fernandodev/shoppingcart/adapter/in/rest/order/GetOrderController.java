package org.fernandodev.shoppingcart.adapter.in.rest.order;

import static org.fernandodev.shoppingcart.adapter.in.rest.common.ControllerCommons.clientErrorException;

import org.fernandodev.shoppingcart.adapter.in.rest.common.OrderIdParser;
import org.fernandodev.shoppingcart.adapter.in.rest.order.dto.OrderDto;
import org.fernandodev.shoppingcart.application.port.in.order.GetOrderUseCase;
import org.fernandodev.shoppingcart.application.port.in.order.OrderNotFoundException;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class GetOrderController {
  private final GetOrderUseCase getOrderUseCase;

  public GetOrderController(GetOrderUseCase getOrderUseCase) {
    this.getOrderUseCase = getOrderUseCase;
  }

  @GetMapping("/{orderId}")
  public OrderDto getOrder(@PathVariable String orderId) {
    OrderId id = OrderIdParser.parseOrderId(orderId);

    try {
      Order order = getOrderUseCase.get(id);
      return OrderDto.fromDomainModel(order);
    } catch (OrderNotFoundException e) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "No se encontró la orden solicitada");
    }
  }
}
