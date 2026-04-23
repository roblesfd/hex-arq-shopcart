package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.repository;

import java.util.List;
import java.util.UUID;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.OrderJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderSpringDataRepository extends JpaRepository<OrderJpaEntity, UUID> {
  List<OrderJpaEntity> findAllByCustomerId(UUID customerId);
}
