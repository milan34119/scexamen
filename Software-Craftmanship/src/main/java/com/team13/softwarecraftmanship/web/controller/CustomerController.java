package com.team13.softwarecraftmanship.web.controller;

import com.team13.softwarecraftmanship.application.commands.AddCustomerUseCase;
import com.team13.softwarecraftmanship.application.queries.GetAllCustomersUseCase;
import com.team13.softwarecraftmanship.domain.model.Customer;
import com.team13.softwarecraftmanship.web.dto.CustomerRequest;
import com.team13.softwarecraftmanship.web.dto.CustomerResponse;
import com.team13.softwarecraftmanship.web.dto.CustomerTierResponse;
import com.team13.softwarecraftmanship.web.dto.ErrorResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final AddCustomerUseCase addCustomerUseCase;
    private final GetAllCustomersUseCase getAllCustomersUseCase;

    public CustomerController(AddCustomerUseCase addCustomerUseCase, GetAllCustomersUseCase getAllCustomersUseCase) {
        this.addCustomerUseCase = addCustomerUseCase;
        this.getAllCustomersUseCase = getAllCustomersUseCase;
    }

    @PostMapping
    public ResponseEntity<?> addCustomer(@RequestBody CustomerRequest request) {
        try {
            Customer customer = addCustomerUseCase.execute(
                request.getName(),
                request.getEmail(),
                request.isHasMembershipCard()
            );

            CustomerResponse response = new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.hasCustomerCard()
            );
            return ResponseEntity.ok(response);
        } catch (IllegalStateException e) {
            String message = e.getMessage() != null ? e.getMessage() : "Customer with this email already exists";
            return ResponseEntity.status(409)
                    .body(new ErrorResponse(409, message));
        }
    }

    @GetMapping
    public List<CustomerResponse> getAllCustomers() {
        return getAllCustomersUseCase.execute().stream()
                .map(customer -> new CustomerResponse(
                        customer.getId(),
                        customer.getName(),
                        customer.getEmail(),
                        customer.hasCustomerCard()
                ))
                .collect(Collectors.toList());
    }

    @GetMapping("/{customerId}/tier")
    public ResponseEntity<?> getCustomerTier(@PathVariable("customerId") Long customerId) {
        Customer customer = getAllCustomersUseCase.execute().stream()
                .filter(c -> c.getId().equals(customerId))
                .findFirst()
                .orElse(null);

        if (customer == null || !customer.hasCustomerCard()) {
            return ResponseEntity.notFound().build();
        }

        CustomerTierResponse response = new CustomerTierResponse(
                customer.getCustomerCard().getTier(),
                customer.getCustomerCard().getPoints(),
                customer.getCustomerCard().getTotalSpend()
        );

        return ResponseEntity.ok(response);
    }



}
