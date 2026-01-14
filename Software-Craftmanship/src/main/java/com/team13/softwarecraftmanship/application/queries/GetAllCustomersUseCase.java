package com.team13.softwarecraftmanship.application.queries;

import com.team13.softwarecraftmanship.domain.model.Customer;
import com.team13.softwarecraftmanship.domain.repository.CustomerRepository;

import java.util.List;

public class GetAllCustomersUseCase {

    private final CustomerRepository customerRepository;

    public GetAllCustomersUseCase(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> execute() {
        return customerRepository.findAll();
    }
}
