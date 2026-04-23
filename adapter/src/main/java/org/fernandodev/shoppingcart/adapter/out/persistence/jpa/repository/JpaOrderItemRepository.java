package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.repository;

import java.util.UUID;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.mapper.OrderItemJpaEntityMapper;
import org.fernandodev.shoppingcart.application.port.out.persistence.OrderItemRepository;
import org.fernandodev.shoppingcart.model.order.OrderItem;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

@ConditionalOnProperty(name = "persistence", havingValue = "postgresql")
@Repository
public class JpaOrderItemRepository implements OrderItemRepository {
  private final OrderItemSpringDataRepository springDataRepository;

  public JpaOrderItemRepository(OrderItemSpringDataRepository springDataRepository) {
    this.springDataRepository = springDataRepository;
  }

  @Override
  public void save(OrderItem item, UUID orderId) {
    springDataRepository.save(OrderItemJpaEntityMapper.toJpaEntity(item));
  }
}
