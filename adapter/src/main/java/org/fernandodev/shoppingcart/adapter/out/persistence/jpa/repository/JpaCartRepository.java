package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.repository;

import jakarta.transaction.Transactional;
import java.util.Optional;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.CartJpaEntity;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.mapper.CartJpaEntityMapper;
import org.fernandodev.shoppingcart.application.port.out.persistence.CartRepository;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

@ConditionalOnProperty(name = "persistence", havingValue = "postgresql")
@Repository
public class JpaCartRepository implements CartRepository {
  private final CartSpringDataRepository springDataRepository;

  public JpaCartRepository(CartSpringDataRepository springDataRepository) {
    this.springDataRepository = springDataRepository;
  }

  @Override
  @Transactional
  public void save(Cart cart) {
    springDataRepository.save(CartJpaEntityMapper.toJpaEntity(cart));
  }

  @Override
  public Optional<Cart> findById(CartId cartId) {
    Optional<CartJpaEntity> cartJpaEntity = springDataRepository.findById(cartId.value());
    return cartJpaEntity.map(CartJpaEntityMapper::toModelEntity);
  }

  @Override
  @Transactional
  public void deleteById(CartId cartId) {
    springDataRepository.deleteById(cartId.value());
  }
}
