package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.mapper;

import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.CustomerJpaEntity;
import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;

public final class CustomerJpaEntityMapper {
  private CustomerJpaEntityMapper() {}

  public static CustomerJpaEntity toJpaEntity(Customer customer) {
    CustomerJpaEntity entity = new CustomerJpaEntity();

    entity.setId(customer.getCustomerId().value());

    return entity;
  }

  public static Customer toModelEntity(CustomerJpaEntity entity) {
    return new Customer(new CustomerId(entity.getId()));
  }
}
