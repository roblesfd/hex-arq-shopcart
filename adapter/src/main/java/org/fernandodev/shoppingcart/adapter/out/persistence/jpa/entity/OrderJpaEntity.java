package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;
import org.fernandodev.shoppingcart.model.order.OrderStatus;

@Entity
@Table(name = "orders")
@Getter
@Setter
public class OrderJpaEntity {

  @Id private UUID id;

  @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
  @JoinColumn(name = "customer_id")
  private CustomerJpaEntity customer;

  private BigDecimal totalAmount;

  private String currency;

  @Enumerated(EnumType.STRING)
  private OrderStatus status;

  private LocalDateTime createdAt;

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
  @JoinColumn(name = "order_id")
  private List<OrderItemJpaEntity> items = new ArrayList<>();
}
