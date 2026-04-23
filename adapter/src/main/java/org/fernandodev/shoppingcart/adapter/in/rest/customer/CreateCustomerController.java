package org.fernandodev.shoppingcart.adapter.in.rest.customer;

import org.fernandodev.shoppingcart.adapter.in.rest.customer.dto.CustomerDto;
import org.fernandodev.shoppingcart.application.port.in.customer.CreateCustomerUseCase;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customers")
public class CreateCustomerController {
  private final CreateCustomerUseCase createCustomerUseCase;

  public CreateCustomerController(CreateCustomerUseCase createCustomerUseCase) {
    this.createCustomerUseCase = createCustomerUseCase;
  }

  @PostMapping
  public CustomerDto createCustomer(@RequestBody CustomerDto customerDto) {
    return CustomerDto.fromDomainModel(createCustomerUseCase.create(customerDto.id()));
  }
}
