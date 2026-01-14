package com.team13.softwarecraftmanship.infrastructure.adapter;

import com.team13.softwarecraftmanship.domain.model.Customer;
import com.team13.softwarecraftmanship.domain.repository.CustomerRepository;
import com.team13.softwarecraftmanship.infrastructure.entity.CustomerEntity;
import com.team13.softwarecraftmanship.infrastructure.repository.JpaCustomerRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CustomerRepositoryAdapter implements CustomerRepository {

    private final JpaCustomerRepository jpa;

    public CustomerRepositoryAdapter(JpaCustomerRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Customer save(Customer customer) {
        CustomerEntity saved = jpa.save(CustomerEntity.fromDomain(customer));
        return saved.toDomain();
    }

    @Override
    public List<Customer> findAll() {
        return jpa.findAll().stream()
                .map(CustomerEntity::toDomain)
                .toList();
    }

    @Override
    public Optional<Customer> findByEmail(String email) {
        return jpa.findByEmailIgnoreCase(email)
                .map(CustomerEntity::toDomain);
    }

    @Override
    public Customer findById(Long id) {
        CustomerEntity entity = jpa.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
        return entity.toDomain();
    }
}
