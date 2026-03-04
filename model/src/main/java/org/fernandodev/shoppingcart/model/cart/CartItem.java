package org.fernandodev.shoppingcart.model.cart;

import lombok.Getter;
import lombok.experimental.Accessors;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.product.Product;

import java.util.Objects;

@Getter
@Accessors(fluent = true)
public class CartItem {
    private final Product product;
    private Quantity quantity;

    public CartItem(Product product, Quantity quantity) {
        this.product = Objects.requireNonNull(product);
        this.quantity = Objects.requireNonNull(quantity);
    }

    void increase(Quantity quantity, int itemsInStock) throws NotEnoughItemsInStockException {

        Quantity newQuantity = new Quantity(this.quantity.value() + quantity.value());

        if(itemsInStock < newQuantity.value()) {
            throw new NotEnoughItemsInStockException(
                "Producto %s tiene menos elementos en stock (%d) que la cantidad total solicitada (%d)"
                .formatted(
                    product.getId(),
                    product.getAvailableStock(),
                    newQuantity.value()), product.getAvailableStock()
            );
        }
        this.quantity = newQuantity;
    }

    void changeQuantity(Quantity newQuantity) {
        this.quantity = Objects.requireNonNull(newQuantity);
    }

    Money subtotal() {
        return product.getPrice().multiply(quantity.value());
    }
}
