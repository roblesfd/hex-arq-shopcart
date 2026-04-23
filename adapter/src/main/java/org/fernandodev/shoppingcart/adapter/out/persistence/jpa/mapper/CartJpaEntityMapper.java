package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.mapper;

import java.util.stream.Collectors;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.CartItemJpaEntity;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.CartJpaEntity;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.fernandodev.shoppingcart.model.cart.CartItem;

public final class CartJpaEntityMapper {
  private CartJpaEntityMapper() {}

  public static CartJpaEntity toJpaEntity(Cart cart) {
    CartJpaEntity entity = new CartJpaEntity();

    entity.setId(cart.id().value());
    entity.setItems(
        cart.items().stream().map(item -> toJpaEntity(entity, item)).collect(Collectors.toList()));

    return entity;
  }

  public static CartItemJpaEntity toJpaEntity(CartJpaEntity cartEntity, CartItem item) {
    CartItemJpaEntity entity = new CartItemJpaEntity();

    entity.setId(item.id());
    entity.setProduct(ProductJpaEntityMapper.toJpaEntity(item.product()));
    entity.setQuantity(item.quantity().value());

    return entity;
  }

  public static Cart toModelEntity(CartJpaEntity entity) {
    CartId id = new CartId(entity.getId());
    Cart cart = new Cart(id);

    for (CartItemJpaEntity itemEntity : entity.getItems()) {
      cart.putProductIgnoringNotEnoughItemsInStock(
          ProductJpaEntityMapper.toModelEntity(itemEntity.getProduct()),
          itemEntity.getQuantity(),
          itemEntity.getId());
    }

    return cart;
  }
}
