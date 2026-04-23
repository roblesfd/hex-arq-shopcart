package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.repository;

import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.mapper.CartItemJpaEntityMapper;
import org.fernandodev.shoppingcart.application.port.out.persistence.CartItemRepository;
import org.fernandodev.shoppingcart.model.cart.CartItem;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

@ConditionalOnProperty(name = "persistence", havingValue = "postgresql")
@Repository
public class JpaCartItemRepository implements CartItemRepository {
  private final CartItemSpringDataRepository springDataRepository;

  public JpaCartItemRepository(CartItemSpringDataRepository springDataRepository) {
    this.springDataRepository = springDataRepository;
  }

  @Override
  public void save(CartItem item) {
    springDataRepository.save(CartItemJpaEntityMapper.toJpaEntity(item));
  }
}
