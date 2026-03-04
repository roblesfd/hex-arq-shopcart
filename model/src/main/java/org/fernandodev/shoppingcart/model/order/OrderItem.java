package org.fernandodev.shoppingcart.model.order;

import lombok.RequiredArgsConstructor;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.cart.Quantity;
import org.fernandodev.shoppingcart.model.product.ProductId;

@RequiredArgsConstructor
public class OrderItem {
    private final ProductId productId;
    private final String productName;
    private final Money unitPrice;
    private final Quantity quantity;
    private final Money subtotal;

    Money subtotal()  {
        return subtotal;
    }
}
