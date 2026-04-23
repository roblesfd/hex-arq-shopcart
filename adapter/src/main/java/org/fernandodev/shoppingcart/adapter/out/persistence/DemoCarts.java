package org.fernandodev.shoppingcart.adapter.out.persistence;

import org.fernandodev.shoppingcart.model.cart.*;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public final class DemoCarts {
    private static Cart cart;

    public static Cart createCart()  {
        cart = new Cart(new CartId(UUID.fromString("77175e05-e5fe-4cf0-83f8-91d33517bb1c")));

        try {
            cart.addItem(
                DemoProducts.DEMO_PRODUCTS.get(
                    getRandomValue(DemoProducts.DEMO_PRODUCTS.size())
                ),
                new Quantity(getRandomValue(10)),
                UUID.fromString("6698b129-c8f3-45a8-8652-cfb5d830a9d7")
            );

            cart.addItem(
                DemoProducts.DEMO_PRODUCTS.get(
                    getRandomValue(DemoProducts.DEMO_PRODUCTS.size())
                ),
                new Quantity(getRandomValue(10)),
                UUID.fromString("4595c652-8557-43bf-91c7-bcfc2a5a6191")
            );

            cart.addItem(
                DemoProducts.DEMO_PRODUCTS.get(
                    getRandomValue(DemoProducts.DEMO_PRODUCTS.size())
                ),
                new Quantity(getRandomValue(10)),
                UUID.fromString("0f344a1f-7802-4582-b788-c631579a8fe3")
            );
        } catch (NotEnoughItemsInStockException e) {
            throw new RuntimeException(e);
        }

        return cart;
    }

    private static int getRandomValue(int max){
        return ThreadLocalRandom.current().nextInt(1, max);
    }
}
