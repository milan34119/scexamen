package com.team13.softwarecraftmanship.infrastructure.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import com.team13.softwarecraftmanship.domain.model.Game;

@Entity
@Table(name = "games", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"title", "platform", "secondHand"})
})
public class GameEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String platform;
    private double price;
    private double rentPrice;
    private boolean secondHand;
    private LocalDate releaseDate;
    private boolean availableForSale;
    private boolean availableForRent;
    private int stockForSale;
    private int stockForRent;

    public GameEntity() {}

    public static GameEntity fromDomain(Game game) {
        GameEntity e = new GameEntity();
        e.id = game.getId();
        e.title = game.getTitle();
        e.platform = game.getPlatform();
        e.price = game.getPrice();
        e.rentPrice = game.getRentPrice();
        e.secondHand = game.isSecondHand();
        e.releaseDate = game.getReleaseDate();
        e.availableForSale = game.isAvailableForSale();
        e.availableForRent = game.isAvailableForRent();
        e.stockForSale = game.getStockForSale();
        e.stockForRent = game.getStockForRent();
        return e;
    }

    public Game toDomain() {
        return new Game.Builder()
                .id(id)
                .title(title)
                .platform(platform)
                .price(price)
                .rentPrice(rentPrice)
                .secondHand(secondHand)
                .releaseDate(releaseDate)
                .availableForSale(availableForSale)
                .availableForRent(availableForRent)
                .stockForSale(stockForSale)
                .stockForRent(stockForRent)
                .build();
    }
}
