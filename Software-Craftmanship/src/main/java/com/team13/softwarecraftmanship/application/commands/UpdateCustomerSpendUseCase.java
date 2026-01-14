package com.team13.softwarecraftmanship.application.commands;

import com.team13.softwarecraftmanship.domain.model.Customer;
import com.team13.softwarecraftmanship.domain.repository.CustomerRepository;
import com.team13.softwarecraftmanship.domain.service.SpendingBasedLoyaltyPolicy;

public class UpdateCustomerSpendUseCase {

    private final CustomerRepository customerRepository;
    private final SpendingBasedLoyaltyPolicy loyaltyPolicy;

    public UpdateCustomerSpendUseCase(CustomerRepository customerRepository,
                                      SpendingBasedLoyaltyPolicy loyaltyPolicy) {
        this.customerRepository = customerRepository;
        this.loyaltyPolicy = loyaltyPolicy;
    }

    public Customer execute(Long customerId, double purchaseAmount) {
        Customer customer = customerRepository.findById(customerId);

        if (customer == null || !customer.hasCustomerCard()) {
            return customer;
        }

        customer.getCustomerCard().increaseSpend(purchaseAmount);

        customer.getCustomerCard().setTier(
                loyaltyPolicy.determineTier(customer.getCustomerCard())
        );

        return customerRepository.save(customer);
    }
}
