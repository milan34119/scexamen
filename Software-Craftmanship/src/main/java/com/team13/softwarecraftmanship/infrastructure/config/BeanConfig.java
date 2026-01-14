package com.team13.softwarecraftmanship.infrastructure.config;

import com.team13.softwarecraftmanship.application.commands.AddCustomerUseCase;
import com.team13.softwarecraftmanship.application.commands.AddGameUseCase;
import com.team13.softwarecraftmanship.application.commands.MarkGameAsSoldUseCase;
import com.team13.softwarecraftmanship.application.commands.RentGameUseCase;
import com.team13.softwarecraftmanship.application.commands.ReturnRentalUseCase;
import com.team13.softwarecraftmanship.application.commands.UpdateCustomerSpendUseCase;
import com.team13.softwarecraftmanship.application.commands.UpdateGameStockUseCase;
import com.team13.softwarecraftmanship.application.queries.FindGameByTitleUseCase;
import com.team13.softwarecraftmanship.application.queries.GetAllCustomersUseCase;
import com.team13.softwarecraftmanship.application.queries.GetAllGamesUseCase;
import com.team13.softwarecraftmanship.application.queries.GetAvailableGamesUseCase;
import com.team13.softwarecraftmanship.application.queries.GetRentalsByCustomerEmailUseCase;
import com.team13.softwarecraftmanship.application.queries.GetRentalsByGameTitleUseCase;
import com.team13.softwarecraftmanship.application.usecases.*;
import com.team13.softwarecraftmanship.domain.repository.CustomerRepository;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;
import com.team13.softwarecraftmanship.domain.repository.RentalRepository;
import com.team13.softwarecraftmanship.domain.service.SpendingBasedLoyaltyPolicy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public SpendingBasedLoyaltyPolicy loyaltyPolicy() {
        return new SpendingBasedLoyaltyPolicy();
    }

    @Bean
    public AddGameUseCase addGameUseCase(GameRepository repo) {
        return new AddGameUseCase(repo);
    }

    @Bean
    public GetAllGamesUseCase getAllGamesUseCase(GameRepository repo) {
        return new GetAllGamesUseCase(repo);
    }

    @Bean
    public FindGameByTitleUseCase findGameByTitleUseCase(GameRepository repo) {
        return new FindGameByTitleUseCase(repo);
    }

    @Bean
    public GetAvailableGamesUseCase getAvailableGamesUseCase(GameRepository repo) {
        return new GetAvailableGamesUseCase(repo);
    }

    @Bean
    public MarkGameAsSoldUseCase markGameAsSoldUseCase(GameRepository repo) {
        return new MarkGameAsSoldUseCase(repo);
    }

    @Bean
    public AddCustomerUseCase addCustomerUseCase(CustomerRepository repo) {
        return new AddCustomerUseCase(repo);
    }

    @Bean
    public GetAllCustomersUseCase getAllCustomersUseCase(CustomerRepository repo) {
        return new GetAllCustomersUseCase(repo);
    }

    @Bean
    public UpdateCustomerSpendUseCase updateCustomerSpendUseCase(
            CustomerRepository customerRepository,
            SpendingBasedLoyaltyPolicy loyaltyPolicy
    ) {
        return new UpdateCustomerSpendUseCase(customerRepository, loyaltyPolicy);
    }

@Bean
public RentGameUseCase rentGameUseCase(
        GameRepository gameRepository,
        CustomerRepository customerRepository,
        RentalRepository rentalRepository,
        UpdateCustomerSpendUseCase updateCustomerSpendUseCase
) {
    return new RentGameUseCase(gameRepository, customerRepository, rentalRepository, updateCustomerSpendUseCase);
}


    @Bean
    public GetRentalsByGameTitleUseCase getRentalsByGameTitleUseCase(RentalRepository rentalRepository) {
        return new GetRentalsByGameTitleUseCase(rentalRepository);
    }

    @Bean
    public GetRentalsByCustomerEmailUseCase getRentalsByCustomerEmailUseCase(RentalRepository rentalRepository) {
        return new GetRentalsByCustomerEmailUseCase(rentalRepository);
    }

    @Bean
    public ReturnRentalUseCase returnRentalUseCase(RentalRepository rentalRepository, GameRepository gameRepository) {
        return new ReturnRentalUseCase(rentalRepository, gameRepository);
    }

    @Bean
    public UpdateGameStockUseCase updateGameStockUseCase(GameRepository gameRepository) {
        return new UpdateGameStockUseCase(gameRepository);
    }
    
    
}
