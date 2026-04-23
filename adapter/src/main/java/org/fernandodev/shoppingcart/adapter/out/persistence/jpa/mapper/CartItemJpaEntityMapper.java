package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.mapper;

import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.CartItemJpaEntity;
import org.fernandodev.shoppingcart.model.cart.CartItem;

public final class CartItemJpaEntityMapper {
  public static CartItemJpaEntity toJpaEntity(CartItem item) {
    CartItemJpaEntity entity = new CartItemJpaEntity();
    entity.setId(item.id());
    entity.setProduct(ProductJpaEntityMapper.toJpaEntity(item.product()));
    entity.setQuantity(item.quantity().value());

    return entity;
  }
}
