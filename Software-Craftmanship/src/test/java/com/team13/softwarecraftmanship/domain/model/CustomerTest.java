package com.team13.softwarecraftmanship.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    @Test
    void builderCreatesCustomerWithGivenFields() {
        Customer customer = new Customer.Builder()
                .id(1L)
                .name("Alice")
                .email("alice@example.com")
                .build();

        assertEquals(1L, customer.getId());
        assertEquals("Alice", customer.getName());
        assertEquals("alice@example.com", customer.getEmail());
        assertFalse(customer.hasCustomerCard());
        assertNull(customer.getCustomerCard());
    }

    @Test
    void hasCustomerCardReturnsTrueWhenCardPresent() {
        CustomerCard card = new CustomerCard(100.0, CardTier.SILVER);

        Customer customer = new Customer.Builder()
                .id(2L)
                .name("Bob")
                .email("bob@example.com")
                .customerCard(card)
                .build();

        assertTrue(customer.hasCustomerCard());
        assertSame(card, customer.getCustomerCard());
    }
}
