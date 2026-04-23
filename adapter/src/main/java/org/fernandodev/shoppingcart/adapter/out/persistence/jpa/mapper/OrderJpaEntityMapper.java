package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.mapper;

import java.util.Currency;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.OrderItemJpaEntity;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.OrderJpaEntity;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.cart.Quantity;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.fernandodev.shoppingcart.model.order.OrderItem;
import org.fernandodev.shoppingcart.model.product.ProductId;

public final class OrderJpaEntityMapper {

  public static OrderJpaEntity toJpaEntity(Order order) {
    OrderJpaEntity jpaEntity = new OrderJpaEntity();

    jpaEntity.setId(order.id().value());
    jpaEntity.setCustomer(CustomerJpaEntityMapper.toJpaEntity(order.customer()));
    jpaEntity.setTotalAmount(order.totalAmount().amount());
    jpaEntity.setCurrency(order.totalAmount().currency().toString());
    jpaEntity.setStatus(order.status());
    jpaEntity.setCreatedAt(order.createdAt());
    jpaEntity.setItems(
        order.items().stream().map(item -> toItemJpaEntity(jpaEntity, item)).toList());

    return jpaEntity;
  }

  public static Order toModelEntity(OrderJpaEntity orderJpaEntity) {
    return new Order(
        new OrderId(orderJpaEntity.getId()),
        CustomerJpaEntityMapper.toModelEntity(orderJpaEntity.getCustomer()),
        orderJpaEntity.getItems().stream()
            .map(item -> toItemModelEntity(orderJpaEntity, item))
            .toList(),
        Currency.getInstance(orderJpaEntity.getCurrency()));
  }

  public static OrderItemJpaEntity toItemJpaEntity(OrderJpaEntity orderJpaEntity, OrderItem item) {
    OrderItemJpaEntity itemJpaEntity = new OrderItemJpaEntity();

    itemJpaEntity.setId(item.productId().value());
    itemJpaEntity.setProductName(item.productName());
    itemJpaEntity.setUnitPrice(item.unitPrice().amount());
    itemJpaEntity.setCurrency(item.unitPrice().currency().toString());
    itemJpaEntity.setQuantity(item.quantity().value());

    return itemJpaEntity;
  }

  public static OrderItem toItemModelEntity(
      OrderJpaEntity orderJpaEntity, OrderItemJpaEntity item) {
    return new OrderItem(
        item.getId(),
        new ProductId(item.getId()),
        item.getProductName(),
        Money.of(item.getUnitPrice(), Currency.getInstance(item.getCurrency())),
        new Quantity(item.getQuantity()));
  }
}
