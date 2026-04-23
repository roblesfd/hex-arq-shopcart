package org.fernandodev.shoppingcart.adapter.in.rest.common;

import static org.fernandodev.shoppingcart.adapter.in.rest.common.ControllerCommons.clientErrorException;

import java.util.UUID;
import org.fernandodev.shoppingcart.model.product.ProductId;
import org.springframework.http.HttpStatus;

public final class ProductIdParser {

  private ProductIdParser() {}

  public static ProductId parseProductId(String value) {
    if (value == null) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "Falta el 'productId'");
    }

    try {
      return new ProductId(UUID.fromString(value));
    } catch (IllegalArgumentException e) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "Invalid 'productId'");
    }
  }
}
