package org.fernandodev.shoppingcart.adapter.in.rest.cart;

import static org.fernandodev.shoppingcart.adapter.in.rest.common.ControllerCommons.clientErrorException;

import org.fernandodev.shoppingcart.adapter.in.rest.cart.dto.CartDto;
import org.fernandodev.shoppingcart.adapter.in.rest.cart.dto.ChangeCartStatusRequestDto;
import org.fernandodev.shoppingcart.adapter.in.rest.common.CartIdParser;
import org.fernandodev.shoppingcart.application.port.in.cart.CartNotFoundException;
import org.fernandodev.shoppingcart.application.port.in.cart.ChangeCartStatusUseCase;
import org.fernandodev.shoppingcart.model.cart.Cart;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.fernandodev.shoppingcart.model.cart.CartStatus;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carts")
public class ChangeCartStatusController {
  private final ChangeCartStatusUseCase changeCartStatusUseCase;

  public ChangeCartStatusController(ChangeCartStatusUseCase changeCartStatusUseCase) {
    this.changeCartStatusUseCase = changeCartStatusUseCase;
  }

  @PutMapping("/{cartId}/change-status")
  public CartDto changeStatus(@PathVariable String cartId, @RequestBody ChangeCartStatusRequestDto statusRequest) {
    CartId id = CartIdParser.parseCartId(cartId);

    try {
      Cart cart = changeCartStatusUseCase.changeCartStatus(id, CartStatus.valueOf(statusRequest.status()));
      return CartDto.fromDomainModel(cart);
    } catch (CartNotFoundException e) {
      throw clientErrorException(HttpStatus.BAD_REQUEST, "El carrito solicitado no existe");
    }
  }
}
