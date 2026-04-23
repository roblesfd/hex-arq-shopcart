package org.fernandodev.shoppingcart.adapter.in.rest.common;

import static org.fernandodev.shoppingcart.adapter.in.rest.common.ControllerCommons.clientErrorException;

import java.util.UUID;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.springframework.http.HttpStatus;

public final class CustomerIdParser {

  private CustomerIdParser() {}

  public static CustomerId parseCustomerId(String value) {
    try {
      return new CustomerId(UUID.fromString(value));
    } catch (IllegalArgumentException e) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "'customerId' inválido");
    }
  }
}
