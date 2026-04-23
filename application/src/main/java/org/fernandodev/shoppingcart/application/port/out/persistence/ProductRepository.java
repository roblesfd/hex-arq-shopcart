package org.fernandodev.shoppingcart.application.port.out.persistence;

import java.util.List;
import java.util.Optional;
import org.fernandodev.shoppingcart.model.product.Product;
import org.fernandodev.shoppingcart.model.product.ProductId;

public interface ProductRepository {
  void save(Product product);

  Optional<Product> findById(ProductId productId);

  List<Product> findByNameOrDescription(String query);
}
