package org.fernandodev.shoppingcart.adapter.out.persistence.jpa.repository;

import java.util.Optional;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.entity.CustomerJpaEntity;
import org.fernandodev.shoppingcart.adapter.out.persistence.jpa.mapper.CustomerJpaEntityMapper;
import org.fernandodev.shoppingcart.application.port.out.persistence.CustomerRepository;
import org.fernandodev.shoppingcart.model.customer.Customer;
import org.fernandodev.shoppingcart.model.customer.CustomerId;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

@ConditionalOnProperty(name = "persistence", havingValue = "postgresql")
@Repository
public class JpaCustomerRepository implements CustomerRepository {
  private final CustomerSpringDataRepository springDataRepository;

  public JpaCustomerRepository(CustomerSpringDataRepository springDataRepository) {
    this.springDataRepository = springDataRepository;
  }

  @Override
  public void save(Customer customer) {
    CustomerJpaEntity entity = CustomerJpaEntityMapper.toJpaEntity(customer);

    springDataRepository.save(entity);
  }

  @Override
  public Optional<Customer> findByCustomerId(CustomerId customerId) {
    Optional<CustomerJpaEntity> entity = springDataRepository.findById(customerId.value());

    return Optional.of(CustomerJpaEntityMapper.toModelEntity(entity.get()));
  }
}
