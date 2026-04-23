package org.fernandodev.shoppingcart.adapter;

import lombok.RequiredArgsConstructor;
import org.fernandodev.shoppingcart.application.port.in.cart.*;
import org.fernandodev.shoppingcart.application.port.in.customer.CreateCustomerUseCase;
import org.fernandodev.shoppingcart.application.port.in.customer.GetCustomerUseCase;
import org.fernandodev.shoppingcart.application.port.in.order.ChangeOrderStatusUseCase;
import org.fernandodev.shoppingcart.application.port.in.order.CreateOrderUseCase;
import org.fernandodev.shoppingcart.application.port.in.order.GetOrderUseCase;
import org.fernandodev.shoppingcart.application.port.in.product.FindProductsUseCase;
import org.fernandodev.shoppingcart.application.port.out.persistence.CartRepository;
import org.fernandodev.shoppingcart.application.port.out.persistence.CustomerRepository;
import org.fernandodev.shoppingcart.application.port.out.persistence.OrderRepository;
import org.fernandodev.shoppingcart.application.port.out.persistence.ProductRepository;
import org.fernandodev.shoppingcart.application.service.cart.*;
import org.fernandodev.shoppingcart.application.service.customer.CreateCustomerService;
import org.fernandodev.shoppingcart.application.service.customer.GetCustomerService;
import org.fernandodev.shoppingcart.application.service.order.ChangeOrderStatusService;
import org.fernandodev.shoppingcart.application.service.order.CreateOrderService;
import org.fernandodev.shoppingcart.application.service.order.GetOrderService;
import org.fernandodev.shoppingcart.application.service.product.FindProductsService;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@SpringBootApplication
@RequiredArgsConstructor
public class SpringAppConfig {
  private final CartRepository cartRepository;
  private final ProductRepository productRepository;
  private final CustomerRepository customerRepository;
  private final OrderRepository orderRepository;

  @Bean
  AddToCartUseCase addToCartUseCase() {
    return new AddToCartService(cartRepository, productRepository);
  }

  @Bean
  GetCartUseCase getCartUseCase() {
    return new GetCartService(cartRepository);
  }

  @Bean
  ChangeCartStatusUseCase changeCartStatusUseCase() {
    return new ChangeCartStatusService(cartRepository, customerRepository);
  }

  @Bean
  EmptyCartUseCase emptyCartUseCase() {
    return new EmptyCartService(cartRepository);
  }

  @Bean
  RemoveItemCartUseCase removeItemCartUseCase() {
    return new RemoveItemCartService(cartRepository, productRepository);
  }

  @Bean
  CreateCustomerUseCase createCustomerUseCase() {
    return new CreateCustomerService(customerRepository);
  }

  @Bean
  GetCustomerUseCase getCustomerUseCase() {
    return new GetCustomerService(customerRepository);
  }

  @Bean
  ChangeOrderStatusUseCase changeOrderStatusUseCase() {
    return new ChangeOrderStatusService(orderRepository);
  }

  @Bean
  CreateOrderUseCase createOrderUseCase() {
    return new CreateOrderService(orderRepository, customerRepository);
  }

  @Bean
  GetOrderUseCase getOrderUseCase() {
    return new GetOrderService(orderRepository);
  }

  @Bean
  FindProductsUseCase findProductsUseCase() {
    return new FindProductsService(productRepository);
  }
}
