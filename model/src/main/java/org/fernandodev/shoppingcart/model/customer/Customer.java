package org.fernandodev.shoppingcart.model.customer;

import java.util.Objects;
import lombok.Getter;

@Getter
public class Customer {
  private final CustomerId customerId;

  public Customer(CustomerId customerId) {
    this.customerId = Objects.requireNonNull(customerId);
  }
}
