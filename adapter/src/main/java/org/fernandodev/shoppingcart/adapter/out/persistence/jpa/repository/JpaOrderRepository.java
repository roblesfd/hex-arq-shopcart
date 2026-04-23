package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.repository;

import java.util.List;
import java.util.Optional;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.OrderJpaEntity;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.mapper.OrderJpaEntityMapper;
import org.fernandodev.shoppingcart.application.port.out.persistence.OrderRepository;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

@ConditionalOnProperty(name = "persistence", havingValue = "postgresql")
@Repository
public class JpaOrderRepository implements OrderRepository {
  private final OrderSpringDataRepository springDataRepository;

  public JpaOrderRepository(OrderSpringDataRepository springDataRepository) {
    this.springDataRepository = springDataRepository;
  }

  @Override
  public void save(Order order) {
    OrderJpaEntity entity = OrderJpaEntityMapper.toJpaEntity(order);
    springDataRepository.save(entity);
  }

  @Override
  public Optional<Order> findByOrderId(OrderId orderId) {
    Optional<OrderJpaEntity> order = springDataRepository.findById(orderId.value());

    return order.map(OrderJpaEntityMapper::toModelEntity);
  }

  @Override
  public List<Order> findAllByCustomerId(CustomerId customerId) {
    List<OrderJpaEntity> orders = springDataRepository.findAllByCustomerId(customerId.value());

    return orders.stream().map(OrderJpaEntityMapper::toModelEntity).toList();
  }
}
