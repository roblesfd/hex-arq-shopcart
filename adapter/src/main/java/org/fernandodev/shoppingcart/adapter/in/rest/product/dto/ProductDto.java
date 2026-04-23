package org.fernandodev.shoppingcart.adapter.in.rest.product.dto;

import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.product.Product;
import org.fernandodev.shoppingcart.model.product.ProductId;
import org.fernandodev.shoppingcart.model.product.ProductStatus;

public record ProductDto(
    ProductId id,
    String name,
    Money price,
    String description,
    int availableStock,
    ProductStatus status) {
  public static ProductDto fromProductModel(Product product) {
    return new ProductDto(
        product.getId(),
        product.getName(),
        product.getPrice(),
        product.getDescription(),
        product.getAvailableStock(),
        product.getStatus());
  }
}
