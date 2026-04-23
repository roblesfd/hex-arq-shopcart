package org.fernandodev.shoppingcart.adapter.in.rest.product;

import java.util.List;
import org.fernandodev.shoppingcart.adapter.in.rest.product.dto.ProductDto;
import org.fernandodev.shoppingcart.application.port.in.product.FindProductsUseCase;
import org.fernandodev.shoppingcart.model.product.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class FindProductsController {
  private final FindProductsUseCase findProductsUseCase;

  public FindProductsController(FindProductsUseCase findProductsUseCase) {
    this.findProductsUseCase = findProductsUseCase;
  }

  @GetMapping("/search")
  public List<ProductDto> findProducts(@RequestParam String query) {
    List<Product> results = findProductsUseCase.findByNameOrDescription(query);

    return results.stream().map(ProductDto::fromProductModel).toList();
  }
}
