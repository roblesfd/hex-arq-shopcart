package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.repository;

import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.OrderItemJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemSpringDataRepository extends JpaRepository<OrderItemJpaEntity, Long> {}
