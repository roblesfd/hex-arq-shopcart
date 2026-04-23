package org.fernandodev.shoppingcart.adapter.in.rest.cart;

import static org.fernandodev.shoppingcart.adapter.in.rest.common.CartIdParser.parseCartId;
import static org.fernandodev.shoppingcart.adapter.in.rest.common.ControllerCommons.clientErrorException;
import static org.fernandodev.shoppingcart.adapter.in.rest.common.ProductIdParser.parseProductId;

import org.fernandodev.shoppingcart.adapter.in.rest.cart.dto.CartDto;
import org.fernandodev.shoppingcart.application.port.in.cart.AddToCartUseCase;
import org.fernandodev.shoppingcart.application.port.in.cart.ProductNotFoundException;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.fernandodev.shoppingcart.model.cart.NotEnoughItemsInStockException;
import org.fernandodev.shoppingcart.model.product.ProductId;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carts")
public class AddToCartController {
  private final AddToCartUseCase addToCartUseCase;

  public AddToCartController(AddToCartUseCase addToCartUseCase) {
    this.addToCartUseCase = addToCartUseCase;
  }

  @PutMapping("/{cartId}/items")
  public CartDto addLineItem(
      @PathVariable("cartId") String cartIdString,
      @RequestParam("productId") String productIdString,
      @RequestParam("quantity") int quantity) {
    CartId cartId = parseCartId(cartIdString);
    ProductId productId = parseProductId(productIdString);

    try {
      Cart cart = addToCartUseCase.addToCart(cartId, productId, quantity);
      return CartDto.fromDomainModel(cart);
    } catch (ProductNotFoundException e) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "El producto solicitado no existe");
    } catch (NotEnoughItemsInStockException e) {
      throw clientErrorException(
          HttpStatus.BAD_REQUEST, "Solo hay %d unidades en el stock".formatted(e.itemsInStock()));
    }
  }
}
