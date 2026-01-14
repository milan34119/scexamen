package com.team13.softwarecraftmanship.web.dto;

public class CustomerResponse {
    private Long id;
    private String name;
    private String email;
    private boolean hasMembershipCard;

    public CustomerResponse(Long id, String name, String email, boolean hasMembershipCard) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.hasMembershipCard = hasMembershipCard;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public boolean isHasMembershipCard() { return hasMembershipCard; }
}
