package com.team13.softwarecraftmanship.infrastructure.entity;

import com.team13.softwarecraftmanship.domain.model.Customer;
import jakarta.persistence.*;

@Entity
@Table(name = "customers", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"email"})
})
public class CustomerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    @Column(nullable = false)
    private String email;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "card_id")
    private CustomerCardEntity customerCard;  

    public CustomerEntity() {}

    public static CustomerEntity fromDomain(Customer customer) {
        CustomerEntity e = new CustomerEntity();
        e.id = customer.getId();
        e.name = customer.getName();
        e.email = customer.getEmail();

        if (customer.hasCustomerCard()) {
            e.customerCard = CustomerCardEntity.fromDomain(customer.getCustomerCard());
        }

        return e;
    }

    public Customer toDomain() {
        return new Customer.Builder()
                .id(id)
                .name(name)
                .email(email)
                .customerCard(customerCard != null ? customerCard.toDomain() : null)
                .build();
    }
}
