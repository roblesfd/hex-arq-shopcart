package org.fernandodev.shoppingcart.model.cart;

import lombok.experimental.Accessors;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.product.Product;
import org.fernandodev.shoppingcart.model.product.ProductId;

import java.util.Currency;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

@Accessors(fluent = true)
public class Cart {
    private final CartId id;
    private final Map<ProductId, CartItem> items = new LinkedHashMap<>();
    private CartStatus status;

    public Cart(CartId id) {
        this.id = Objects.requireNonNull(id);
        this.status = CartStatus.OPEN;
    }

    // Operaciones de dominio
    public void addItem(Product product, Quantity quantity) throws NotEnoughItemsInStockException {
        ensureOpen();
        items
            .computeIfAbsent(product.getId(), ignored -> new CartItem(product, quantity))
            .increase(quantity, product.getAvailableStock());
    }

    public void removeItem(ProductId productId) {
        ensureOpen();
        items.values().removeIf(i -> i.product().getId().equals(productId));
    }

    public Money total(Currency currency) {
        return items.values()
            .stream()
            .map(CartItem::subtotal)
            .reduce(Money.zero(currency), Money::add);
    }

    public void checkout() {
        ensureOpen();
        if (items.isEmpty()) {
            throw new IllegalStateException("No se puede pagar un carrito vacío");
        }
        this.status = CartStatus.CHECKED_OUT;
    }

    private void ensureOpen() {
        if (status != CartStatus.OPEN) {
            throw new IllegalStateException("El carrito esta cerrado");
        }
    }

    private CartItem findItem(ProductId id) {
        return items.values()
            .stream()
            .filter(i -> i.product().getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    private CartItem getExistingItem(ProductId id) {
        CartItem item = findItem(id);
        if (item == null) {
            throw new IllegalArgumentException("No se encuentra el producto en el carrito");
        }
        return item;
    }
}
