package com.team13.softwarecraftmanship.web.dto;

import java.time.LocalDate;

public class GameRequest {
    public String title;
    public String platform;
    public double price;
    public boolean secondHand;
    public LocalDate releaseDate;
    // als stockForSale/stockForRent niet gespecifieerd zijn, wordt stock gebruikt om beide in te stellen
    public Integer stockForSale;
    public Integer stockForRent;
}
