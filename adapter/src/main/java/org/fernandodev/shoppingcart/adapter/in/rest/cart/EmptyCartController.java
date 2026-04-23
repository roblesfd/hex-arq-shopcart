package org.fernandodev.shoppingcart.adapter.in.rest.cart;

import org.fernandodev.shoppingcart.adapter.in.rest.common.CartIdParser;
import org.fernandodev.shoppingcart.application.port.in.cart.EmptyCartUseCase;
import org.fernandodev.shoppingcart.model.cart.CartId;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carts")
public class EmptyCartController {
  private final EmptyCartUseCase emptyCartUseCase;

  public EmptyCartController(EmptyCartUseCase emptyCartUseCase) {
    this.emptyCartUseCase = emptyCartUseCase;
  }

  @PutMapping("/{cartId}/empty")
  public void emptyCart(@PathVariable String cartId) {
    CartId id = CartIdParser.parseCartId(cartId);
    emptyCartUseCase.emptyCart(id);
  }
}
