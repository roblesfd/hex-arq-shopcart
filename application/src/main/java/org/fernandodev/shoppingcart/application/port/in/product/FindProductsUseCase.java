package org.fernandodev.shoppingcart.application.port.in.product;

import org.fernandodev.shoppingcart.model.product.Product;

import java.util.List;

public interface FindProductsUseCase {
    List<Product> findByNameOrDescription(String query);
}
