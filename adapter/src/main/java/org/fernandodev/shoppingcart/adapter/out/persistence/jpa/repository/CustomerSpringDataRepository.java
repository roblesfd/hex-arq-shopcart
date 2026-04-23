package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.repository;

import java.util.UUID;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.CustomerJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerSpringDataRepository extends JpaRepository<CustomerJpaEntity, UUID> {}
