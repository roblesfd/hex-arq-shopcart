package org.fernandodev.shoppingcart.adapter.in.rest.cart;

import static org.fernandodev.shoppingcart.adapter.in.rest.common.ControllerCommons.clientErrorException;

import org.fernandodev.shoppingcart.adapter.in.rest.cart.dto.CartDto;
import org.fernandodev.shoppingcart.adapter.in.rest.cart.dto.RemoveItemCartRequestDto;
import org.fernandodev.shoppingcart.adapter.in.rest.common.CartIdParser;
import org.fernandodev.shoppingcart.adapter.in.rest.common.ProductIdParser;
import org.fernandodev.shoppingcart.application.port.in.cart.ProductNotFoundException;
import org.fernandodev.shoppingcart.application.port.in.cart.RemoveItemCartUseCase;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.fernandodev.shoppingcart.model.product.ProductId;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carts")
public class RemoveItemCartController {
  private final RemoveItemCartUseCase removeItemCartUseCase;

  public RemoveItemCartController(RemoveItemCartUseCase removeItemCartUseCase) {
    this.removeItemCartUseCase = removeItemCartUseCase;
  }

  @PutMapping("/{cartId}")
  public CartDto removeItem(@PathVariable String cartId, @RequestBody String productId) {
    CartId parsedCartId = CartIdParser.parseCartId(cartId);
    ProductId parsedProductId = ProductIdParser.parseProductId(productId);

    try {
      Cart cart = removeItemCartUseCase.removeItem(parsedCartId, parsedProductId);
      return CartDto.fromDomainModel(cart);
    } catch (ProductNotFoundException e) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "El producto solicitado no existe");
    }
  }
}
