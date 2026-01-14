package com.team13.softwarecraftmanship.domain.repository;

import java.util.List;
import java.util.Optional;

import com.team13.softwarecraftmanship.domain.model.Customer;

public interface CustomerRepository {
    Customer save(Customer customer);
    Optional<Customer> findByEmail(String email);
    List<Customer> findAll();
    Customer findById(Long id);
    
}
