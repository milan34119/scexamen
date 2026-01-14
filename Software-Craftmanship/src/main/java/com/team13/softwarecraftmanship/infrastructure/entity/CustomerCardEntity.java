package com.team13.softwarecraftmanship.infrastructure.entity;

import com.team13.softwarecraftmanship.domain.model.CardTier;
import com.team13.softwarecraftmanship.domain.model.CustomerCard;
import jakarta.persistence.*;

@Entity
@Table(name = "customer_cards")
public class CustomerCardEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double totalSpend;

    @Enumerated(EnumType.STRING)
    private CardTier tier;

    public CustomerCardEntity() {}

    public static CustomerCardEntity fromDomain(CustomerCard card) {
        CustomerCardEntity e = new CustomerCardEntity();
        e.totalSpend = card.getTotalSpend();
        e.tier = card.getTier();
        return e;
    }

    public CustomerCard toDomain() {
        return new CustomerCard(totalSpend, tier);
    }
}
