package com.team13.softwarecraftmanship.application.commands;

import com.team13.softwarecraftmanship.domain.model.CardTier;
import com.team13.softwarecraftmanship.domain.model.Customer;
import com.team13.softwarecraftmanship.domain.model.CustomerCard;
import com.team13.softwarecraftmanship.domain.repository.CustomerRepository;

public class AddCustomerUseCase {

    private final CustomerRepository customerRepository;

    public AddCustomerUseCase(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer execute(String name, String email, boolean createCustomerCard) {
        // check of customer met gegeven email al bestaat
        customerRepository.findByEmail(email).ifPresent(existing -> {
            throw new IllegalStateException("Customer with email already exists: " + existing.getEmail());
        });

        CustomerCard card = null;

        if (createCustomerCard) {
            card = new CustomerCard(0.0, CardTier.BRONZE);
        }

        Customer customer = new Customer.Builder()
                .name(name)
                .email(email)
                .customerCard(card) 
                .build();

        return customerRepository.save(customer);
    }
}
