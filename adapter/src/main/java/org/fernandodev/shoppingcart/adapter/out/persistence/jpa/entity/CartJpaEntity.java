package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import java.util.*;
import lombok.Getter;
import lombok.Setter;
import org.fernandodev.shoppingcart.model.cart.CartStatus;

@Entity
@Table(name = "carts")
@Getter
@Setter
public class CartJpaEntity {

  @Id private UUID id;

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
  @JoinColumn(name = "cart_id")
  private List<CartItemJpaEntity> items = new ArrayList<>();

  @Enumerated(EnumType.STRING)
  private CartStatus status;
}
