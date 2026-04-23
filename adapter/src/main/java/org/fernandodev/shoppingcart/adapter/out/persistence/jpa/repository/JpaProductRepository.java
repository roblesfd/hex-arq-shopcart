package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.repository;

import java.util.List;
import java.util.Optional;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.ProductJpaEntity;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.mapper.ProductJpaEntityMapper;
import org.fernandodev.shoppingcart.application.port.out.persistence.ProductRepository;
import org.fernandodev.shoppingcart.model.product.Product;
import org.fernandodev.shoppingcart.model.product.ProductId;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

@ConditionalOnProperty(name = "persistence", havingValue = "postgresql")
@Repository
public class JpaProductRepository implements ProductRepository {
  private final ProductSpringDataRepository springDataRepository;

  public JpaProductRepository(ProductSpringDataRepository springDataRepository) {
    this.springDataRepository = springDataRepository;
  }

  @Override
  public void save(Product product) {
    ProductJpaEntity entity = ProductJpaEntityMapper.toJpaEntity(product);
    springDataRepository.save(entity);
  }

  @Override
  public Optional<Product> findById(ProductId productId) {
    Optional<ProductJpaEntity> entity = springDataRepository.findById(productId.value());

    return entity.map(ProductJpaEntityMapper::toModelEntity);
  }

  @Override
  public List<Product> findByNameOrDescription(String query) {
    List<ProductJpaEntity> products = springDataRepository.findByNameOrDescriptionLike(query);

    return ProductJpaEntityMapper.toModelEntities(products);
  }
}
