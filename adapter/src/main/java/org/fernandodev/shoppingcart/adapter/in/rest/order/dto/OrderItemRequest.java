package org.fernandodev.shoppingcart.adapter.in.rest.order.dto;

import java.math.BigDecimal;

public record OrderItemRequest(
    String id,
    String productId,
    String productName,
    Double amount,
    String currency,
    int quantity) {}
