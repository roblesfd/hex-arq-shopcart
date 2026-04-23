package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.mapper;

import java.util.Currency;
import java.util.List;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.ProductJpaEntity;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.product.Product;
import org.fernandodev.shoppingcart.model.product.ProductId;

public class ProductJpaEntityMapper {
  private ProductJpaEntityMapper() {}

  public static ProductJpaEntity toJpaEntity(Product product) {
    ProductJpaEntity entity = new ProductJpaEntity();
    entity.setId(product.getId().value());
    entity.setName(product.getName());
    entity.setDescription(product.getDescription());
    entity.setPrice(product.getPrice().amount());
    entity.setCurrency(product.getPrice().currency().toString());
    entity.setAvailableStock(product.getAvailableStock());
    entity.setStatus(product.getStatus());

    return entity;
  }

  public static Product toModelEntity(ProductJpaEntity jpaEntity) {
    return new Product(
        new ProductId(jpaEntity.getId()),
        jpaEntity.getName(),
        Money.of(jpaEntity.getPrice(), Currency.getInstance(jpaEntity.getCurrency())),
        jpaEntity.getDescription(),
        jpaEntity.getAvailableStock(),
        jpaEntity.getStatus());
  }

  public static List<Product> toModelEntities(List<ProductJpaEntity> jpaEntities) {
    return jpaEntities.stream().map(ProductJpaEntityMapper::toModelEntity).toList();
  }
}
