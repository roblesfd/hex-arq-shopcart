package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;
import org.fernandodev.shoppingcart.model.product.ProductStatus;

@Entity
@Table(name = "products")
@Getter
@Setter
public class ProductJpaEntity {

  @Id private UUID id;

  private String name;

  private String description;

  private BigDecimal price;

  private String currency;

  private int availableStock;

  @Enumerated(EnumType.STRING)
  private ProductStatus status;
}
