package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.mapper;

import java.util.Currency;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.OrderItemJpaEntity;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.cart.Quantity;
import org.fernandodev.shoppingcart.model.order.OrderItem;
import org.fernandodev.shoppingcart.model.product.ProductId;

public final class OrderItemJpaEntityMapper {
  private OrderItemJpaEntityMapper() {}

  public static OrderItemJpaEntity toJpaEntity(OrderItem item) {
    OrderItemJpaEntity entity = new OrderItemJpaEntity();

    entity.setId(item.id());
    entity.setProductName(item.productName());
    entity.setUnitPrice(item.unitPrice().amount());
    entity.setCurrency(item.unitPrice().currency().toString());
    entity.setQuantity(item.quantity().value());

    return entity;
  }

  public static OrderItem toModelEntity(OrderItemJpaEntity entity) {
    OrderItem item =
        new OrderItem(
            entity.getId(),
            new ProductId(entity.getId()),
            entity.getProductName(),
            new Money(entity.getUnitPrice(), Currency.getInstance(entity.getCurrency())),
            new Quantity(entity.getQuantity()));

    return item;
  }
}
