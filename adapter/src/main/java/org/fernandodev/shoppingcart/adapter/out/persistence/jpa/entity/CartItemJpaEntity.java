package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import java.util.UUID;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Entity
@Table(name = "cart_items")
@Getter
@Setter
public class CartItemJpaEntity {
  @Id private UUID id;

  @OneToOne
  @JoinColumn(name = "product_id")
  @NonNull
  private ProductJpaEntity product;

  @NonNull private int quantity;
}
