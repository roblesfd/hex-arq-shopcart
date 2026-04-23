package org.fernandodev.shoppingcart.application.port.in.product;

import java.util.List;
import org.fernandodev.shoppingcart.model.product.Product;

public interface FindProductsUseCase {
  List<Product> findByNameOrDescription(String query);
}
