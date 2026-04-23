package org.fernandodev.shoppingcart.adapter.in.rest.cart;

import static org.fernandodev.shoppingcart.adapter.in.rest.common.ControllerCommons.clientErrorException;

import org.fernandodev.shoppingcart.adapter.in.rest.cart.dto.CartDto;
import org.fernandodev.shoppingcart.adapter.in.rest.common.CartIdParser;
import org.fernandodev.shoppingcart.application.port.in.cart.CartNotFoundException;
import org.fernandodev.shoppingcart.application.port.in.cart.GetCartUseCase;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/carts")
public class GetCartController {
  private final GetCartUseCase getCartUseCase;

  public GetCartController(GetCartUseCase getCartUseCase) {
    this.getCartUseCase = getCartUseCase;
  }

  @GetMapping("/{cartId}")
  public CartDto getCart(@PathVariable String cartId) {
    CartId id = CartIdParser.parseCartId(cartId);
    Cart cart = null;
    try {
      cart = getCartUseCase.getCart(id);
    } catch (CartNotFoundException e) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "El carrito solicitado no existe");
    }

    return CartDto.fromDomainModel(cart);
  }
}
