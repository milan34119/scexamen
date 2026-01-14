package com.team13.softwarecraftmanship.domain.model;

public class Customer {

    private Long id;
    private String name;
    private String email;
    private CustomerCard customerCard;

    private Customer(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
        this.customerCard = builder.customerCard;
    }

    public static class Builder {
        private Long id;
        private String name;
        private String email;
        private CustomerCard customerCard;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder customerCard(CustomerCard customerCard) {
            this.customerCard = customerCard;
            return this;
        }

        public Customer build() {
            return new Customer(this);
        }
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public boolean hasCustomerCard() { return customerCard != null; }
    public CustomerCard getCustomerCard() { return customerCard; }
}
