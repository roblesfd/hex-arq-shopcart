package org.fernandodev.shoppingcart.adapter.out.persistence.inmemory;

import org.fernandodev.shoppingcart.application.port.out.persistence.CartItemRepository;
import org.fernandodev.shoppingcart.model.cart.CartItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryCartItemRepository implements CartItemRepository {
    private final Map<UUID, List<CartItem>> cartItems = new ConcurrentHashMap<>();

    @Override
    public void save(CartItem item) {
        cartItems.computeIfAbsent(item.id(), k -> new ArrayList<>()).add(item);
    }
}
