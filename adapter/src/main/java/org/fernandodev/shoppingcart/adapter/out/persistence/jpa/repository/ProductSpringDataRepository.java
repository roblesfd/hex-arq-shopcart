package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.repository;

import java.util.List;
import java.util.UUID;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.ProductJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductSpringDataRepository extends JpaRepository<ProductJpaEntity, UUID> {
  @Query("SELECT p FROM ProductJpaEntity p WHERE p.name LIKE ?1 OR p.description LIKE ?1")
  List<ProductJpaEntity> findByNameOrDescriptionLike(String pattern);
}
