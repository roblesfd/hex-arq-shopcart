package org.fernandodev.shoppingcart.application.service.product;

import org.fernandodev.shoppingcart.application.port.in.product.FindProductsUseCase;
import org.fernandodev.shoppingcart.application.port.out.persistence.ProductRepository;
import org.fernandodev.shoppingcart.model.product.Product;

import java.util.List;
import java.util.Objects;

public class FindProductsService implements FindProductsUseCase {
    private final ProductRepository productRepository;

    public FindProductsService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> findByNameOrDescription(String query) {
        Objects.requireNonNull(query, "'query' no puede ser null");

        if(query.length() < 4) {
            throw new IllegalArgumentException("El valor de búsqueda debe tener al menos 4 carácteres");
        }

        return productRepository.findByNameOrDescription(query);

    }
}
