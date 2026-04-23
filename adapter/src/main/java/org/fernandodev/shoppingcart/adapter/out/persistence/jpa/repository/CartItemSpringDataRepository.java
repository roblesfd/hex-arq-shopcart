package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.repository;

import java.util.UUID;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.CartItemJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemSpringDataRepository extends JpaRepository<CartItemJpaEntity, UUID> {}
