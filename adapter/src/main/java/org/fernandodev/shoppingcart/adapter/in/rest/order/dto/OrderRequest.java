package org.fernandodev.shoppingcart.adapter.in.rest.order.dto;

import java.util.List;

public record OrderRequest(
        String customerId,
        List<OrderItemRequest> items,
        Double amount,
        String currency
) {}
