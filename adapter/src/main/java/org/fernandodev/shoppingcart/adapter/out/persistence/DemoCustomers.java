package org.fernandodev.shoppingcart.adapter.out.persistence;

import java.util.List;
import java.util.UUID;

import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

public final class DemoCustomers {
  public static final Customer CUSTOMER_1 = new Customer(new CustomerId(UUID.fromString("fbff12b3-21ee-450c-9556-533f6b80f257")));
  public static final Customer CUSTOMER_2 = new Customer(new CustomerId(UUID.fromString("73d32953-af19-4440-bb3b-479a90eb55dc")));
  public static final Customer CUSTOMER_3 = new Customer(new CustomerId(UUID.fromString("3be53c16-e506-43f8-8d98-3087902f12c6")));
  public static final Customer CUSTOMER_4 = new Customer(new CustomerId(UUID.fromString("c4e88946-be2f-4882-bd9b-6e87e3d18c4b")));

  public static final List<Customer> DEMO_CUSTOMERS =
      List.of(CUSTOMER_1, CUSTOMER_2, CUSTOMER_3, CUSTOMER_4);
}
