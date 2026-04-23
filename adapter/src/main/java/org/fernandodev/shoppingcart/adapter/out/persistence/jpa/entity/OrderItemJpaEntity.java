package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "order_items")
@Getter
@Setter
public class OrderItemJpaEntity {

  @Id private UUID id;

  private String productName;

  private BigDecimal unitPrice;

  private String currency;

  private int quantity;
}
