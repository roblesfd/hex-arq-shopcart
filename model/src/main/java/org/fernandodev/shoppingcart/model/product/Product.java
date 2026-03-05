package org.fernandodev.shoppingcart.model.product;

import lombok.*;
import org.fernandodev.shoppingcart.model.Money;

import java.util.Objects;

@Getter
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Product {
    private final ProductId id;
    private String name;
    private Money price;
    private String description;
    private int availableStock;
    private ProductStatus status;

    public Product(ProductId id, String name, Money price, String description, int availableStock, ProductStatus status) {
        this.id = Objects.requireNonNull(id,"ProductId no puede ser null");
        validateName(name);
        validatePrice(price);
        validateDescription(description);

        this.name = name;
        this.price = price;
        this.description = description;
        this.availableStock = availableStock;
        this.status = status;
    }

    // Operaciones del dominio
    public void changePrice(Money newPrice) {
        validatePrice(newPrice);
        this.price = newPrice;
    }

    public void increaseStock(int quantity) {
        validatePositiveQuantity(quantity);
        this.availableStock += quantity;
    }

    public void decreaseStock(int quantity) {
        validatePositiveQuantity(quantity);
        if (this.availableStock < quantity) {
            throw new IllegalStateException("Stock insuficiente");
        }
        this.availableStock -= quantity;
    }

    public void activate() {
        this.status = ProductStatus.ACTIVE;
    }
    public void deactivate() {
        this.status = ProductStatus.INACTIVE;
    }
    public boolean isActive() {
        return this.status == ProductStatus.ACTIVE;
    }

    public boolean hasSufficientStock(int requestedQuantity) {
        return requestedQuantity > 0 && availableStock >= requestedQuantity;
    }

    // Invariantes
    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede ser null o vacío");
        }
    }

    private void validatePrice(Money price) {
        if(price == null || price.isZero()) {
            throw new IllegalArgumentException("El precio debe ser mayor a cero");
        }
    }

    private void validateDescription(String desc) {
        if(desc == null || desc.length() <= 10) {
            throw new IllegalArgumentException("La descripción debe tener al menos 10 carácteres");
        }
    }

    private void validateStock(int stock) {
        if(stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
    }

    private void validatePositiveQuantity(int quantity) {
        if(quantity < 0) {
            throw new IllegalArgumentException("El valor de quantity debe ser positivo");
        }
    }
}
