package org.fernandodev.shoppingcart.adapter.in.rest.order;

import static org.fernandodev.shoppingcart.adapter.in.rest.common.ControllerCommons.clientErrorException;

import org.fernandodev.shoppingcart.adapter.in.rest.common.OrderIdParser;
import org.fernandodev.shoppingcart.adapter.in.rest.order.dto.OrderDto;
import org.fernandodev.shoppingcart.application.port.in.order.ChangeOrderStatusUseCase;
import org.fernandodev.shoppingcart.application.port.in.order.OrderNotFoundException;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.fernandodev.shoppingcart.model.order.OrderStatus;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class ChangeOrderStatusController {
  private final ChangeOrderStatusUseCase changeOrderStatusUseCase;

  public ChangeOrderStatusController(ChangeOrderStatusUseCase changeOrderStatus) {
    this.changeOrderStatusUseCase = changeOrderStatus;
  }

  @PutMapping("/{orderId}")
  public OrderDto changeStatus(@PathVariable String orderId, @RequestBody String status) {
    OrderId parsedOrderId = OrderIdParser.parseOrderId(orderId);

    try {
      Order order =
          changeOrderStatusUseCase.changeStatus(parsedOrderId, OrderStatus.valueOf(status));
      return OrderDto.fromDomainModel(order);
    } catch (OrderNotFoundException e) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "No se encontró la orden solicitada");
    }
  }
}
