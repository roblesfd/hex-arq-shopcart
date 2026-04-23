package org.fernandodev.shoppingcart.model.order;

import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.cart.Quantity;
import org.fernandodev.shoppingcart.model.product.ProductId;

@RequiredArgsConstructor
@Accessors(fluent = true)
@Getter
public class OrderItem {
  private final UUID id;
  private final ProductId productId;
  private final String productName;
  private final Money unitPrice;
  private final Quantity quantity;

  Money subtotal() {
    return unitPrice.multiply(quantity.value());
  }
}
