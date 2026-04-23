package org.fernandodev.shoppingcart.adapter.out.persistence;

import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.Quantity;
import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.order.Order;
import org.fernandodev.shoppingcart.model.order.OrderId;
import org.fernandodev.shoppingcart.model.order.OrderItem;
import org.fernandodev.shoppingcart.model.product.Product;

import java.util.Currency;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;

public class DemoOrders {

    public static Order createOrderFromCart(Cart cart, Customer customer) {

        List<OrderItem> items = cart.items().stream()
                .map(item -> new OrderItem(
                    UUID.randomUUID(),
                    item.product().getId(),
                    item.product().getName(),
                    item.product().getPrice(),
                    item.quantity()
                ))
                .toList();

        return new Order(
            new OrderId(UUID.fromString("e34002bf-ae44-4559-8eed-8c34281bdb83")),
            customer,
            items,
            Currency.getInstance("MXN")
        );
    }

    private static OrderItem createOrderItem() {
        Product product = DemoProducts.DEMO_PRODUCTS.get(random(1, DemoProducts.DEMO_PRODUCTS.size()));

        int quantityValue = ThreadLocalRandom.current()
                .nextInt(1, 6);

        return new OrderItem(
            UUID.randomUUID(),
            product.getId(),
            product.getName(),
            product.getPrice(),
            new Quantity(quantityValue)
        );
    }

    private static int random(int minInclusive, int maxExclusive) {
        return ThreadLocalRandom.current()
            .nextInt(minInclusive, maxExclusive);
    }
}
