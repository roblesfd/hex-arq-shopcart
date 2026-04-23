package org.fernandodev.shoppingcart.adapter.in.rest.common;

import static org.fernandodev.shoppingcart.adapter.in.rest.common.ControllerCommons.clientErrorException;

import java.util.UUID;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.springframework.http.HttpStatus;

public final class OrderIdParser {

  private OrderIdParser() {}

  public static OrderId parseOrderId(String value) {
    try {
      return new OrderId(UUID.fromString(value));
    } catch (IllegalArgumentException e) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "'orderId' inválido");
    }
  }
}
